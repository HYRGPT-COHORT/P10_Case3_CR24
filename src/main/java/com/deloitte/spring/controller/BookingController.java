
package com.deloitte.spring.controller;

import com.deloitte.spring.dto.SessionUserDTO;
import com.deloitte.spring.dao.FlightDAO;
import com.deloitte.spring.dto.AddPassengerRequestDTO;
import com.deloitte.spring.dto.BookFlightRequestDTO;
import com.deloitte.spring.dto.BookingConfirmationViewDTO;
import com.deloitte.spring.dto.BookingDraftSessionDTO;
import com.deloitte.spring.dto.FlightDetailsViewDTO;
import com.deloitte.spring.model.Flight;
import com.deloitte.spring.service.BookingService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.time.LocalDate;

/**
 * BookingController
 * Orchestrates the end-to-end booking flow:
 * 1) ensure user is logged in (start)
 * 2) capture journey date + passenger count (booking form)
 * 3) capture passenger details for each passenger (multi-step)
 * 4) re-check inventory and complete booking
 *
 * Uses HttpSession to store a "draft" booking across multiple requests.
 */
@Controller
@RequestMapping("/booking")
public class BookingController {

  /**
   * Session key where we store the in-progress booking (flightId, journeyDate,
   * passengerCount, and passenger forms).
   */
  private static final String SESSION_DRAFT = "BOOKING_DRAFT";

  /**
   * DAO/repository for fetching flight data.
   */
  private final FlightDAO flightRepository;

  /**
   * Service for booking operations such as seat availability and booking completion.
   */
  private final BookingService bookingService;

  /**
   * Constructor injection of dependencies.
   */
  public BookingController(FlightDAO flightRepository, BookingService bookingService) {
    this.flightRepository = flightRepository;
    this.bookingService = bookingService;
  }

  /**
   * GET /booking/start/{flightId}
   * Entry point for booking. If user is not logged in:
   * - store the intended URL in session for post-login redirect
   * - redirect to /login
   * If user is logged in:
   * - redirect to the booking form for the selected flight
   */
  @GetMapping("/start/{flightId}")
  public String start(@PathVariable("flightId") Long flightId, HttpSession session) {
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(AuthController.SESSION_USER);
    if (u == null) {
      session.setAttribute(AuthController.REDIRECT_AFTER_LOGIN, "/booking/start/" + flightId);
      return "redirect:/login";
    }
    return "redirect:/booking/" + flightId + "/form";
  }

  /**
   * GET /booking/{flightId}/form
   * Displays the booking form for a given flight:
   * - loads flight details (redirects home if not found)
   * - initializes bookingForm if not already present
   * - sets minJourneyDate to today (UI validation)
   */
  @GetMapping("/{flightId}/form")
  public String showBookingForm(@PathVariable("flightId") Long flightId, Model model) {
    Flight flight = flightRepository.findById(flightId);
    if (flight == null) return "redirect:/";

    // Provide flight info to the view using a view-focused DTO.
    model.addAttribute("flight", toFlightDetailsViewDto(flight));

    // Ensure a form-backing object exists so the view can bind fields.
    if (!model.containsAttribute("bookingForm")) {
      model.addAttribute("bookingForm", new BookFlightRequestDTO());
    }

    // Used by the UI to prevent selecting a past journey date.
    model.addAttribute("minJourneyDate", LocalDate.now().toString());
    return "booking/bookFlight";
  }

  /**
   * POST /booking/{flightId}/form
   * Submits the booking form:
   * - validates form fields
   * - checks seat availability for chosen date
   * - stores a draft booking in session
   * - redirects to passenger entry step 1
   */
  @PostMapping("/{flightId}/form")
  public String submitBookingForm(@PathVariable("flightId") Long flightId,
                                  @Valid @ModelAttribute("bookingForm") BookFlightRequestDTO form,
                                  BindingResult br,
                                  HttpSession session,
                                  Model model) {
    // Re-load flight for display if we need to re-render the page.
    Flight flight = flightRepository.findById(flightId);
    if (flight == null) return "redirect:/";

    model.addAttribute("flight", toFlightDetailsViewDto(flight));
    model.addAttribute("minJourneyDate", LocalDate.now().toString());

    // If validation fails, show the form again with errors.
    if (br.hasErrors()) return "booking/bookFlight";

    // Business rule: ensure enough seats for the requested passenger count.
    int available = bookingService.getAvailableSeats(flightId, form.getJourneyDate());
    if (available < form.getPassengerCount()) {
      br.reject("seats.insufficient",
          "Only " + available + " seat(s) available for the selected date.");
      return "booking/bookFlight";
    }

    // Create and store the in-progress draft booking in session for multi-step flow.
    BookingDraftSessionDTO draft = new BookingDraftSessionDTO();
    draft.setFlightId(flightId);
    draft.setJourneyDate(form.getJourneyDate());
    draft.setPassengerCount(form.getPassengerCount());

    session.setAttribute(SESSION_DRAFT, draft);

    // Move to passenger info collection (first passenger).
    return "redirect:/booking/passenger/1";
  }

  /**
   * GET /booking/passenger/{index}
   * Displays passenger details form for a given passenger index.
   * - requires an active draft in session
   * - validates the index is within [1..passengerCount]
   */
  @GetMapping("/passenger/{index}")
  public String showPassenger(@PathVariable("index") int index,
                              HttpSession session,
                              Model model) {
    BookingDraftSessionDTO draft = (BookingDraftSessionDTO) session.getAttribute(SESSION_DRAFT);
    if (draft == null) return "redirect:/";

    // Guard against invalid URL indexes.
    if (index < 1 || index > draft.getPassengerCount()) return "redirect:/booking/passenger/1";

    // New blank passenger form for this step.
    model.addAttribute("passengerForm", new AddPassengerRequestDTO());
    model.addAttribute("index", index);
    model.addAttribute("total", draft.getPassengerCount());
    return "booking/addPassenger";
  }

  /**
   * POST /booking/passenger/{index}
   * Submits passenger details for the given index:
   * - validates form
   * - stores passenger in the session draft
   * - if not last passenger: redirects to next passenger form
   * - if last passenger: re-checks seats, ensures logged in, completes booking
   * - then clears session draft and shows confirmation
   */
  @PostMapping("/passenger/{index}")
  public String submitPassenger(@PathVariable("index") int index,
                                @Valid @ModelAttribute("passengerForm") AddPassengerRequestDTO passengerForm,
                                BindingResult br,
                                HttpSession session,
                                Model model) {
    BookingDraftSessionDTO draft = (BookingDraftSessionDTO) session.getAttribute(SESSION_DRAFT);
    if (draft == null) return "redirect:/";

    // Guard against invalid index.
    if (index < 1 || index > draft.getPassengerCount()) return "redirect:/booking/passenger/1";

    // Needed for the view in case we re-render due to validation errors.
    model.addAttribute("index", index);
    model.addAttribute("total", draft.getPassengerCount());

    // If validation fails, show the same passenger page with errors.
    if (br.hasErrors()) return "booking/addPassenger";

    // Persist passenger details into the draft at the correct index.
    draft.setPassenger(index, passengerForm);
    session.setAttribute(SESSION_DRAFT, draft);

    // If there are more passengers to enter, move to the next step.
    if (!draft.isLastPassenger(index)) {
      return "redirect:/booking/passenger/" + (index + 1);
    }

    // Final safety check: seats could have changed while user entered passenger details.
    int available = bookingService.getAvailableSeats(draft.getFlightId(), draft.getJourneyDate());
    if (available < draft.getPassengerCount()) {
      br.reject("seats.insufficient", "Seats just sold out. Please try a different date.");
      return "booking/addPassenger";
    }

    // Ensure the user is still authenticated before completing booking.
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(AuthController.SESSION_USER);
    if (u == null || u.getUserId() == null) {
      session.setAttribute(AuthController.REDIRECT_AFTER_LOGIN, "/booking/passenger/" + index);
      return "redirect:/login";
    }

    // Complete booking (typically writes booking + passengers to DB, returns booking ID).
    Long bookingId = bookingService.completeBooking(u.getUserId(), draft);

    // Clear draft from session after successful completion to prevent double-submit/reuse.
    session.removeAttribute(SESSION_DRAFT);

    // Build confirmation object for the UI.
    BookingConfirmationViewDTO confirmation = new BookingConfirmationViewDTO();
    confirmation.setBookingId(bookingId);
    confirmation.setFlightId(draft.getFlightId());
    confirmation.setJourneyDate(draft.getJourneyDate());
    confirmation.setPassengerCount(draft.getPassengerCount());

    // Add confirmation attributes used by the confirmation page.
    model.addAttribute("bookingId", bookingId);
    model.addAttribute("confirmation", confirmation);

    return "booking/bookingConfirmed";
  }

  /**
   * Helper method to convert Flight entity/model into a view DTO
   * tailored for display (avoids leaking entity structure to the UI).
   */
  private FlightDetailsViewDTO toFlightDetailsViewDto(Flight f) {
    FlightDetailsViewDTO dto = new FlightDetailsViewDTO();
    dto.setFlightId(f.getFlightId());
    dto.setFlightNumber(f.getFlightNumber());
    dto.setSource(f.getSource());
    dto.setDestination(f.getDestination());
    dto.setDepartureTime(String.valueOf(f.getDepartureTime()));
    dto.setArrivalTime(String.valueOf(f.getArrivalTime()));
    return dto;
  }
}
