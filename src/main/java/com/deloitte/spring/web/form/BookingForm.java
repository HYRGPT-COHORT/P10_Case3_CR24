
package com.deloitte.spring.web.form;

import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

public class BookingForm {
  @NotNull(message = "Journey date is required")
  @FutureOrPresent(message = "Journey date cannot be in the past")
  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private LocalDate journeyDate;

  @NotNull(message = "Number of passengers is required")
  @Min(value = 1, message = "Minimum 1 passenger")
  @Max(value = 10, message = "Maximum 10 passengers allowed")
  private Integer passengerCount;

  public LocalDate getJourneyDate() { return journeyDate; }
  public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }

  public Integer getPassengerCount() { return passengerCount; }
  public void setPassengerCount(Integer passengerCount) { this.passengerCount = passengerCount; }
}