
package com.deloitte.spring.controller;

import com.deloitte.spring.dto.LoginRequestDTO;
import com.deloitte.spring.dto.SessionUserDTO;
import com.deloitte.spring.dto.SignupRequestDTO;
import com.deloitte.spring.dto.UserResponseDTO;
import com.deloitte.spring.service.AuthService;
import com.deloitte.spring.web.form.LoginForm;
import com.deloitte.spring.web.form.SignupForm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

/**
 * AuthController
 * Handles signup, login, and logout flows for the application.
 * Uses server-side sessions to store the authenticated user context.
 */
@Controller
public class AuthController {

  /**
   * Session key for storing the authenticated user object.
   */
  public static final String SESSION_USER = "AUTH_USER";

  /**
   * Session key for storing the authenticated user's role (string).
   * Useful for quick checks without deserializing full user object.
   */
  public static final String SESSION_ROLE = "AUTH_ROLE";

  /**
   * Session key used to store an originally requested URL when the user
   * was redirected to login (post-login redirect support).
   */
  public static final String REDIRECT_AFTER_LOGIN = "REDIRECT_AFTER_LOGIN";

  /**
   * Service that contains authentication business logic (signup/login).
   */
  private final AuthService authService;

  /**
   * Constructor injection for the authentication service dependency.
   */
  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  /**
   * GET /signup
   * Displays the signup page and adds a new form-backing object to the model.
   */
  @GetMapping("/signup")
  public String signupForm(Model model) {
    model.addAttribute("signupForm", new SignupForm());
    return "signup";
  }

  /**
   * POST /signup
   * Validates incoming signup form data.
   * - On validation errors: re-renders the signup page.
   * - On service-level failure (e.g., email already exists): shows error message.
   * - On success: redirects to the login page.
   */
  @PostMapping("/signup")
  public String signup(@Valid @ModelAttribute("signupForm") SignupForm form,
                       BindingResult br,
                       Model model) {
    // If Bean Validation found any issues, return the same view to show errors.
    if (br.hasErrors()) return "signup";

    // Map web form -> service DTO (keeps controller independent of persistence model).
    SignupRequestDTO req = new SignupRequestDTO();
    req.setEmail(form.getEmail());
    req.setPassword(form.getPassword());
    req.setRole(form.getRole());

    // Delegate signup logic to service layer.
    UserResponseDTO res = authService.signup(req);

    // Handle service error (e.g., duplicate email, validation failure, etc.).
    if (!res.isSuccess()) {
      model.addAttribute("signupError", res.getMessage());
      return "signup";
    }

    // Redirect to login (PRG pattern to avoid re-submitting signup on refresh).
    return "redirect:/login";
  }

  /**
   * GET /login
   * Displays the login page.
   * Ensures a form-backing object exists in the model (useful if returning
   * to this page with pre-populated model attributes).
   */
  @GetMapping("/login")
  public String loginForm(Model model) {
    if (!model.containsAttribute("loginForm")) {
      model.addAttribute("loginForm", new LoginForm());
    }
    return "login";
  }

  /**
   * POST /login
   * Validates incoming login form data and attempts authentication.
   * - On validation errors: re-renders login page.
   * - On authentication failure: shows error message.
   * - On success: stores a SessionUserDTO + role in HttpSession and redirects:
   *     1) to a saved URL if REDIRECT_AFTER_LOGIN exists
   *     2) else to role-based dashboard (admin vs user)
   */
  @PostMapping("/login")
  public String login(@Valid @ModelAttribute("loginForm") LoginForm form,
                      BindingResult br,
                      HttpSession session,
                      Model model) {
    // If Bean Validation failed, return login view to display field errors.
    if (br.hasErrors()) return "login";

    // Map web form -> service DTO for authentication.
    LoginRequestDTO req = new LoginRequestDTO();
    req.setEmail(form.getEmail());
    req.setPassword(form.getPassword());

    // Delegate authentication to service layer.
    UserResponseDTO res = authService.login(req);

    // If login failed, add a user-friendly error to the model and re-render login.
    if (!res.isSuccess()) {
      model.addAttribute("loginError", res.getMessage());
      return "login";
    }

    // Build a lightweight session user object from response data.
    SessionUserDTO su = new SessionUserDTO();
    su.setUserId(res.getUserId());
    su.setEmail(res.getEmail());
    su.setRole(res.getRole());

    // Persist authenticated user context in server-side session.
    session.setAttribute(SESSION_USER, su);

    // Store role separately (trim + null-safe) to simplify later checks.
    session.setAttribute(SESSION_ROLE, (su.getRole() == null) ? "" : su.getRole().trim());

    // If the app stored a "where to go after login" URL, redirect there first.
    String redirect = (String) session.getAttribute(REDIRECT_AFTER_LOGIN);
    if (redirect != null) {
      session.removeAttribute(REDIRECT_AFTER_LOGIN);
      return "redirect:" + redirect;
    }

    // Otherwise route based on role.
    String role = (su.getRole() == null) ? "" : su.getRole().trim();
    if ("ADMIN".equalsIgnoreCase(role) || "ROLE_ADMIN".equalsIgnoreCase(role)) {
      return "redirect:/admin/dashboard";
    }
    return "redirect:/user/dashboard";
  }

  /**
   * GET /logout
   * Logs the user out by invalidating the HTTP session (clears all session attributes).
   * Redirects to the home page afterwards.
   */
  @GetMapping("/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/";
  }
}
