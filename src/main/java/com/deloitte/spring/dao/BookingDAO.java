
package com.deloitte.spring.dao;

import com.deloitte.spring.model.BookingRow;
import java.time.LocalDate;
import java.util.List;

public interface BookingDAO {
  int sumBookedSeats(Long flightId, LocalDate journeyDate);

  long insertBooking(LocalDate bookingDate,
                     LocalDate journeyDate,
                     int seats,
                     double totalPrice,
                     String status,
                     Long flightId,
                     Long userId);

  List<BookingRow> findByUserId(Long userId);

  int cancelBookingForUser(Long bookingId, Long userId);
}
