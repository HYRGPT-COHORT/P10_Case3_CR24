
package com.deloitte.spring.session;

import com.deloitte.spring.web.form.PassengerForm;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingDraft implements Serializable {
  private Long flightId;
  private LocalDate journeyDate;
  private int passengerCount;
  private final List<PassengerForm> passengers = new ArrayList<>();

  public BookingDraft(Long flightId, LocalDate journeyDate, int passengerCount) {
    this.flightId = flightId;
    this.journeyDate = journeyDate;
    this.passengerCount = passengerCount;
    for (int i = 0; i < passengerCount; i++) passengers.add(null);
  }

  public Long getFlightId() { return flightId; }
  public LocalDate getJourneyDate() { return journeyDate; }
  public int getPassengerCount() { return passengerCount; }
  public List<PassengerForm> getPassengers() { return passengers; }

  public void setPassenger(int index1Based, PassengerForm p) {
    passengers.set(index1Based - 1, p);
  }

  public boolean isLastPassenger(int index1Based) {
    return index1Based >= passengerCount;
  }
}