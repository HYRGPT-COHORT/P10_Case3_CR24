
package com.deloitte.spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Business-rule failures (e.g., “already cancelled”, “no seats left”). */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BusinessException extends RuntimeException {
  public BusinessException(String message) { super(message); }
}
