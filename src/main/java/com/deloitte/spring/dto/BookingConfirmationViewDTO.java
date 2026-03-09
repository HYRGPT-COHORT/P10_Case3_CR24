
package com.deloitte.spring.dto;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * View DTO representing the key details shown on a booking confirmation screen.
 *
 * <p>Contains the generated booking identifier, the associated flight identifier, the selected
 * journey date, and the number of passengers confirmed for the booking.</p>
 */
public class BookingConfirmationViewDTO implements Serializable {

  private Long bookingId;
  private Long flightId;
  private LocalDate journeyDate;
  private Integer passengerCount;

  public Long getBookingId() { return bookingId; }
  public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

  public Long getFlightId() { return flightId; }
  public void setFlightId(Long flightId) { this.flightId = flightId; }

  public LocalDate getJourneyDate() { return journeyDate; }
  public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }

  public Integer getPassengerCount() { return passengerCount; }
  public void setPassengerCount(Integer passengerCount) { this.passengerCount = passengerCount; }
}
