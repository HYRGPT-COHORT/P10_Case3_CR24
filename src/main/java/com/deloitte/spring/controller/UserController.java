
package com.deloitte.spring.controller;

import com.deloitte.spring.dto.SessionUserDTO;
import com.deloitte.spring.service.UserBookingService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

import static com.deloitte.spring.controller.AuthController.SESSION_USER;

/**
 * UserController
 * Handles authenticated user pages under "/user", such as:
 * - user dashboard
 * - viewing bookings
 * - viewing tickets for a booking
 * - cancelling a booking
 *
 * Uses HttpSession to identify the logged-in user (SessionUserDTO stored under SESSION_USER).
 */
@Controller
@RequestMapping("/user")
public class UserController {

  /**
   * Service providing user booking operations (list bookings, tickets, cancel).
   */
  private final UserBookingService userBookingService;

  /**
   * Constructor injection of the booking service dependency.
   */
  public UserController(UserBookingService userBookingService) {
    this.userBookingService = userBookingService;
  }

  /**
   * Adds common model attributes for all handler methods in this controller.
   * Populates userEmail from session so views can display it (e.g., header/nav).
   */
  @ModelAttribute
  public void addCommon(Model model, HttpSession session) {
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(SESSION_USER);
    model.addAttribute("userEmail", u == null ? "" : u.getEmail());
  }

  /**
   * GET /user/dashboard
   * Returns the user dashboard view.
   */
  @GetMapping("/dashboard")
  public String dashboard() {
    return "user/dashboard";
  }

  /**
   * GET /user/bookings
   * Displays a list of bookings for the currently logged-in user.
   * - If no session user exists: redirects to /login
   * - Otherwise loads bookings and current date for UI display
   */
  @GetMapping("/bookings")
  public String myBookings(HttpSession session, Model model) {
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(SESSION_USER);
    if (u == null || u.getUserId() == null) return "redirect:/login";

    model.addAttribute("bookings", userBookingService.getBookingsForUser(u.getUserId()));
    model.addAttribute("currentDate", java.time.LocalDate.now().toString());
    return "user/bookings";
  }

  /**
   * GET /user/bookings/{bookingId}/tickets
   * Displays tickets for a specific booking, restricted to the current user.
   * - If not authenticated: redirects to /login
   * - Otherwise loads ticket details for that booking/user
   */
  @GetMapping("/bookings/{bookingId}/tickets")
  public String myTickets(@PathVariable long bookingId, HttpSession session, Model model) {
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(SESSION_USER);
    if (u == null || u.getUserId() == null) return "redirect:/login";

    model.addAttribute("bookingId", bookingId);
    model.addAttribute("tickets", userBookingService.getTicketsForBooking(u.getUserId(), bookingId));
    return "user/tickets";
  }

  /**
   * POST /user/bookings/{bookingId}/cancel
   * Cancels a booking for the current user.
   * - If not authenticated: redirects to /login
   * - Otherwise calls service to cancel and redirects back to bookings list
   */
  @PostMapping("/bookings/{bookingId}/cancel")
  public String cancel(@PathVariable long bookingId, HttpSession session) {
    SessionUserDTO u = (SessionUserDTO) session.getAttribute(SESSION_USER);
    if (u == null || u.getUserId() == null) return "redirect:/login";

    userBookingService.cancelBooking(u.getUserId(), bookingId);
    return "redirect:/user/bookings";
  }
}
