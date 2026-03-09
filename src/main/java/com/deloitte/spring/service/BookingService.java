
package com.deloitte.spring.service;

import com.deloitte.spring.dto.BookingDraftSessionDTO;

import java.time.LocalDate;

public interface BookingService {

  int getAvailableSeats(Long flightId, LocalDate journeyDate);

  Long completeBooking(Long userId, BookingDraftSessionDTO draft);
}
