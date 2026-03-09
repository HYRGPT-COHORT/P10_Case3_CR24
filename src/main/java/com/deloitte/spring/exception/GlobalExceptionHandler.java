
package com.deloitte.spring.exception;


import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  private void common(Model model, HttpServletRequest req, String message) {
    model.addAttribute("path", req.getRequestURI());
    model.addAttribute("message", message);
  }

  @ExceptionHandler(UserAlreadyExistsException.class)
  public String userAlreadyExists(UserAlreadyExistsException ex, Model model, HttpServletRequest req) {
    common(model, req, ex.getMessage());
    return "errors/user-already-exists";
  }

  @ExceptionHandler(UserNotFoundException.class)
  public String userNotFound(UserNotFoundException ex, Model model, HttpServletRequest req) {
    common(model, req, ex.getMessage());
    return "errors/user-not-found";
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public String badRequest(IllegalArgumentException ex, Model model, HttpServletRequest req) {
    common(model, req, ex.getMessage());
    return "errors/bad-request";
  }

  @ExceptionHandler(NoHandlerFoundException.class)
  public String notFound(NoHandlerFoundException ex, Model model, HttpServletRequest req) {
    common(model, req, "The page you requested was not found.");
    return "error/no-handler-found";
  }

  @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
  public String forbidden(Exception ex, Model model, HttpServletRequest req) {
    model.addAttribute("path", req.getRequestURI());
    model.addAttribute("message", "You don't have permission to access this page.");
    return "errors/forbidden";
  }
  @ExceptionHandler(FlightNotFoundException.class)
  public String handle(FlightNotFoundException ex, Model model, HttpServletRequest req) {
    model.addAttribute("message", ex.getMessage());
    model.addAttribute("path", req.getRequestURI());
    return "errors/flight-not-found"; 
  }
  @ExceptionHandler(Exception.class)
  public String any(Exception ex, Model model, HttpServletRequest req) {
    log.error("Unhandled error on {} {}", req.getMethod(), req.getRequestURI(), ex);
    common(model, req, "Something went wrong. Please try again.");
    return "errors/server-error";
  }
}
