
package com.deloitte.spring.exception;

public class FlightNotFoundException extends RuntimeException {
  public FlightNotFoundException(String message) { super(message); }
}
