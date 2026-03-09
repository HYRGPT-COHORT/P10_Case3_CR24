
package com.deloitte.spring.service;

import com.deloitte.spring.model.BookingRow;
import com.deloitte.spring.model.TicketRow;

import java.util.List;

public interface UserBookingService {
List<BookingRow> getBookingsForUser(Long userId);
List<TicketRow> getTicketsForBooking(Long userId, Long bookingId);
boolean cancelBooking(Long userId, Long bookingId);
}
