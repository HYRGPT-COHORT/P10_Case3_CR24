
package com.deloitte.spring.web.form;

import javax.validation.constraints.*;

public class LoginForm {
  @NotBlank(message = "Email is required")
  @Email(message = "Enter a valid email")
  private String email;

  @NotBlank(message = "Password is required")
  @Size(min = 6, max = 255, message = "Password must be 6+ chars")
  private String password;

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
}
