
package com.deloitte.spring.web.form;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class FlightSearchForm {
  @NotBlank(message = "Source is required")
  @Size(max = 50, message = "Source too long")
  private String from;

  @NotBlank(message = "Destination is required")
  @Size(max = 50, message = "Destination too long")
  private String to;

  public String getFrom() { return from; }
  public void setFrom(String from) { this.from = from; }

  public String getTo() { return to; }
  public void setTo(String to) { this.to = to; }
}
