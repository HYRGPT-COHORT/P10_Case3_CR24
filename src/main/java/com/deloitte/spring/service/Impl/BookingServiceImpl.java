
package com.deloitte.spring.service.Impl;

import com.deloitte.spring.dao.BookingDAO;
import com.deloitte.spring.dao.FlightDAO;
import com.deloitte.spring.dao.TicketDAO;
import com.deloitte.spring.dto.AddPassengerRequestDTO;
import com.deloitte.spring.dto.BookingDraftSessionDTO;
import com.deloitte.spring.exception.FlightNotFoundException;
import com.deloitte.spring.model.Flight;
import com.deloitte.spring.service.BookingService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

  private final FlightDAO flightRepository;
  private final BookingDAO bookingRepository;
  private final TicketDAO ticketRepository;

  public BookingServiceImpl(FlightDAO flightRepository,
                            BookingDAO bookingRepository,
                            TicketDAO ticketRepository) {
    this.flightRepository = flightRepository;
    this.bookingRepository = bookingRepository;
    this.ticketRepository = ticketRepository;
  }

  /**
   * @return number of seats available; returns 0 if flight not found
   */
  @Override
  public int getAvailableSeats(Long flightId, LocalDate journeyDate) {
    Flight f = flightRepository.findById(flightId);
    if (f == null) return 0;

    int capacity = (f.getCapacity() == null) ? 0 : f.getCapacity();
    int booked = bookingRepository.sumBookedSeats(flightId, journeyDate);
    return Math.max(0, capacity - booked);
  }

  @Override
  @Transactional
  public Long completeBooking(Long userId, BookingDraftSessionDTO draft) {
    if (userId == null) throw new IllegalArgumentException("UserId is required");
    if (draft == null) throw new IllegalArgumentException("Booking draft is required");
    if (draft.getFlightId() == null) throw new IllegalArgumentException("FlightId is required");
    if (draft.getJourneyDate() == null) throw new IllegalArgumentException("JourneyDate is required");
    if (draft.getPassengerCount() == null || draft.getPassengerCount() < 1) {
      throw new IllegalArgumentException("PassengerCount must be >= 1");
    }

    List<AddPassengerRequestDTO> passengers = draft.getPassengers();
    if (passengers == null || passengers.size() < draft.getPassengerCount()) {
      throw new IllegalStateException("Passenger details are incomplete");
    }

    for (int i = 0; i < draft.getPassengerCount(); i++) {
      if (passengers.get(i) == null) {
        throw new IllegalStateException("Passenger " + (i + 1) + " is missing");
      }
    }

    // 1) Validate flight exists FIRST (so FlightNotFoundException can trigger)
    Flight f = flightRepository.findById(draft.getFlightId());
    if (f == null) throw new FlightNotFoundException("Flight not found");

    // 2) Seat availability (no need to look up flight again)
    int capacity = (f.getCapacity() == null) ? 0 : f.getCapacity();
    int booked = bookingRepository.sumBookedSeats(draft.getFlightId(), draft.getJourneyDate());
    int available = Math.max(0, capacity - booked);

    if (available < draft.getPassengerCount()) {
      throw new IllegalStateException("Insufficient seats available");
    }

    double pricePerSeat = (f.getPricePerSeat() == null) ? 0.0 : f.getPricePerSeat();
    double totalPrice = pricePerSeat * draft.getPassengerCount();

    long bookingId = bookingRepository.insertBooking(
        LocalDate.now(),
        draft.getJourneyDate(),
        draft.getPassengerCount(),
        totalPrice,
        "CONFIRMED",
        draft.getFlightId(),
        userId
    );

    int existingTickets =
        ticketRepository.countTicketsForFlightDate(draft.getFlightId(), draft.getJourneyDate());

    for (int i = 0; i < draft.getPassengerCount(); i++) {
      AddPassengerRequestDTO p = passengers.get(i);
      String seatNo = "S" + (existingTickets + i + 1);

      ticketRepository.insertTicket(
          p.getName(),
          p.getGender(),
          p.getAge(),
          draft.getJourneyDate(),
          seatNo,
          bookingId,
          "CONFIRMED"
      );
    }

    return bookingId;
  }
}
