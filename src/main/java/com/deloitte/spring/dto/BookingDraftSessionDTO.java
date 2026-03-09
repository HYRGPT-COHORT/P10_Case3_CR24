
package com.deloitte.spring.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Session-scoped DTO that holds an in-progress flight booking (“draft”) as the user
 * steps through selecting a flight/date, specifying passenger count, and entering
 * passenger details.
 *
 * <p>Stores the selected flight and journey date, the intended {@code passengerCount},
 * and an index-aligned list of passenger entries where index 0 corresponds to passenger 1.</p>
 *
 * <p>Includes helper methods to update a passenger record by 1-based position and to
 * determine whether a given 1-based index represents the last passenger in the draft.</p>
 */
public class BookingDraftSessionDTO implements Serializable {

  private Long flightId;
  private LocalDate journeyDate;
  private Integer passengerCount;

  // index 0 => passenger 1, etc.
  private List<AddPassengerRequestDTO> passengers = new ArrayList<>();

  public Long getFlightId() { return flightId; }
  public void setFlightId(Long flightId) { this.flightId = flightId; }

  public LocalDate getJourneyDate() { return journeyDate; }
  public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }

  public Integer getPassengerCount() { return passengerCount; }
  public void setPassengerCount(Integer passengerCount) { this.passengerCount = passengerCount; }

  public List<AddPassengerRequestDTO> getPassengers() { return passengers; }
  public void setPassengers(List<AddPassengerRequestDTO> passengers) { this.passengers = passengers; }

  public boolean isLastPassenger(int index1Based) {
    return passengerCount != null && index1Based >= passengerCount;
  }

  public void setPassenger(int index1Based, AddPassengerRequestDTO dto) {
    int idx = index1Based - 1;
    while (passengers.size() <= idx) passengers.add(null);
    passengers.set(idx, dto);
  }
}
