
package com.deloitte.spring.exception;

public class UserNotFoundException extends RuntimeException {
  public UserNotFoundException(String message) { super(message); }
}
