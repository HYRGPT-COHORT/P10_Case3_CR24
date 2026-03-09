
package com.deloitte.spring.dto;

import javax.validation.constraints.*;
import java.io.Serializable;

/**
 * Data Transfer Object (DTO) representing a single passenger’s details submitted during
 * the booking flow.
 *
 * <p>Includes bean validation constraints to ensure required fields are present and that
 * age falls within a valid range.</p>
 *
 * <p>Fields:
 * <ul>
 *   <li>{@code name} - passenger full name (required)</li>
 *   <li>{@code age} - passenger age in years (required, 0–120)</li>
 *   <li>{@code gender} - passenger gender (required)</li>
 * </ul>
 * </p>
 */
public class AddPassengerRequestDTO implements Serializable {

  @NotBlank(message = "Passenger name is required")
  private String name;

  @NotNull(message = "Age is required")
  @Min(value = 0, message = "Age must be valid")
  @Max(value = 120, message = "Age must be valid")
  private Integer age;

  @NotBlank(message = "Gender is required")
  private String gender;

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public Integer getAge() { return age; }
  public void setAge(Integer age) { this.age = age; }

  public String getGender() { return gender; }
  public void setGender(String gender) { this.gender = gender; }
}
