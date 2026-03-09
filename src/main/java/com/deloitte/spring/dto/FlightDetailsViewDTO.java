
package com.deloitte.spring.dto;

import java.io.Serializable;

/**
 * View DTO representing flight details displayed in UI screens (e.g., search results,
 * flight selection, or flight summary panels).
 *
 * <p>Contains the flight identifier, flight number, route (source/destination), and
 * scheduled departure/arrival times (as strings, as provided by the backing service).</p>
 */
public class FlightDetailsViewDTO implements Serializable {

  private Long flightId;
  private String flightNumber;
  private String source;
  private String destination;
  private String departureTime;
  private String arrivalTime;

  public Long getFlightId() { return flightId; }
  public void setFlightId(Long flightId) { this.flightId = flightId; }

  public String getFlightNumber() { return flightNumber; }
  public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

  public String getSource() { return source; }
  public void setSource(String source) { this.source = source; }

  public String getDestination() { return destination; }
  public void setDestination(String destination) { this.destination = destination; }

  public String getDepartureTime() { return departureTime; }
  public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

  public String getArrivalTime() { return arrivalTime; }
  public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
}
