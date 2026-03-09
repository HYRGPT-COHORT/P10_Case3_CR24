
package com.deloitte.spring.dao;

import com.deloitte.spring.model.TicketRow;

import java.time.LocalDate;
import java.util.List;

public interface TicketDAO {
  int countTicketsForFlightDate(Long flightId, LocalDate journeyDate);

  void insertTicket(String passengerName,
                    String gender,
                    int age,
                    LocalDate journeyDate,
                    String seatNo,
                    long bookingId,
                    String status);

  List<TicketRow> findByBookingForUser(Long bookingId, Long userId);

  int cancelTicketsByBooking(Long bookingId);
}
