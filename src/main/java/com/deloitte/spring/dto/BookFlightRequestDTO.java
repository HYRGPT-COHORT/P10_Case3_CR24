
package com.deloitte.spring.dto;

import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * DTO representing a flight booking request submitted by an end user.
 *
 * <p>Captures the requested {@code journeyDate} (must be today or a future date) and the
 * {@code passengerCount} (allowed range: 1–10). Includes bean validation annotations to
 * enforce required fields and basic input constraints, and uses {@link DateTimeFormat}
 * for consistent request binding of the journey date.</p>
 */
public class BookFlightRequestDTO implements Serializable {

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
