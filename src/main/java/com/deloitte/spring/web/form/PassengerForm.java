
package com.deloitte.spring.web.form;

import javax.validation.constraints.*;

public class PassengerForm {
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