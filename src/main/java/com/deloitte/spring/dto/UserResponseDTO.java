
package com.deloitte.spring.dto;

public class UserResponseDTO {
  private boolean success;
  private String message; // null on success if you prefer
  private Long userId;
  private String email;
  private String role;

  public boolean isSuccess() { return success; }
  public void setSuccess(boolean success) { this.success = success; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }

  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getRole() { return role; }
  public void setRole(String role) { this.role = role; }
}
