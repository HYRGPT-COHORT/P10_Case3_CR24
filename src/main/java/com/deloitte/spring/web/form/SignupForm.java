
package com.deloitte.spring.web.form;

import javax.validation.constraints.*;

public class SignupForm {
  @NotBlank(message = "Email is required")
  @Email(message = "Enter a valid email")
  @Size(max = 100, message = "Email too long")
  private String email;

  @NotBlank(message = "Password is required")
  @Size(min = 6, max = 255, message = "Password must be 6+ chars")
  private String password;

  @NotBlank(message = "Role is required")
  @Pattern(regexp = "Admin|User", message = "Role must be Admin or User")
  private String role;

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }

  public String getRole() { return role; }
  public void setRole(String role) { this.role = role; }
}
