
package com.deloitte.spring.web.form;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class AddFlightForm {

  @NotBlank private String flightNumber;
  @NotBlank private String source;
  @NotBlank private String destination;
  @NotBlank private String departureTime;
  @NotBlank private String arrivalTime;

  @NotNull @Min(1) private Integer capacity;
  @NotNull @Positive private Double pricePerSeat;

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
  public Integer getCapacity() { return capacity; }
  public void setCapacity(Integer capacity) { this.capacity = capacity; }
  public Double getPricePerSeat() { return pricePerSeat; }
  public void setPricePerSeat(Double pricePerSeat) { this.pricePerSeat = pricePerSeat; }
}
