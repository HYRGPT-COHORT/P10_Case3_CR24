
package com.deloitte.spring.service.Impl;

import com.deloitte.spring.dao.BookingDAO;
import com.deloitte.spring.dao.FlightDAO;
import com.deloitte.spring.dao.TicketDAO;
import com.deloitte.spring.model.BookingRow;
import com.deloitte.spring.model.Flight;
import com.deloitte.spring.model.TicketRow;
import com.deloitte.spring.service.UserBookingService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation for user booking operations.
 * Orchestrates repositories for booking retrieval, ticket retrieval, and cancellations.
 */
@Service
public class UserBookingServiceImpl implements UserBookingService {

  private final BookingDAO bookingRepository;
  private final TicketDAO ticketRepository;
  private final FlightDAO flightRepository;

  /**
   * This constructor is to initialize UserBookingServiceImpl with required repositories.
   * @param bookingRepository repository for bookings
   * @param ticketRepository repository for tickets
   * @param flightRepository repository for flights
   */
  public UserBookingServiceImpl(BookingDAO bookingRepository,
                                TicketDAO ticketRepository,
                                FlightDAO flightRepository) {
    this.bookingRepository = bookingRepository;
    this.ticketRepository = ticketRepository;
    this.flightRepository = flightRepository;
  }

  /**
   * This method is to fetch all bookings for a user and enrich each booking
   * with the associated flight number (if flight exists).
   * @param userId user identifier
   * @return list of bookings for the user
   */
  @Override
  public List<BookingRow> getBookingsForUser(Long userId) {
    List<BookingRow> list = bookingRepository.findByUserId(userId);

    for (BookingRow b : list) {
      Flight f = flightRepository.findById(b.getFlightId());
      // Fallback: if flight lookup fails, show flightId as a string.
      b.setFlightNumber(f == null ? String.valueOf(b.getFlightId()) : f.getFlightNumber());
      // If your Flight model uses a different getter, change here.
    }

    return list;
  }

  /**
   * This method is to fetch tickets for a booking, constrained to the given user.
   * @param userId user identifier
   * @param bookingId booking identifier
   * @return list of tickets for the booking and user
   */
  @Override
  public List<TicketRow> getTicketsForBooking(Long userId, Long bookingId) {
    return ticketRepository.findByBookingForUser(bookingId, userId);
  }

  /**
   * This method is to cancel a booking for a user and cancel its related tickets.
   * Transactional ensures booking cancel + ticket cancel happen atomically.
   * @param userId user identifier
   * @param bookingId booking identifier
   * @return true if the booking was cancelled; false if no booking updated
   */
  @Transactional
  @Override
  public boolean cancelBooking(Long userId, Long bookingId) {
    int updated = bookingRepository.cancelBookingForUser(bookingId, userId);

    if (updated == 1) {
      ticketRepository.cancelTicketsByBooking(bookingId);
      return true;
    }

    return false;
  }
}
