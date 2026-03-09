
package com.deloitte.spring.controller;

import com.deloitte.spring.service.AdminFlightService;
import com.deloitte.spring.web.form.AddFlightForm;

import java.security.Principal;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * AdminController
 * Handles admin-facing web routes under "/admin" (dashboard, flight creation, flight viewing).
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

  // Service layer dependency used to perform flight/journey operations.
  private final AdminFlightService adminFlightService;

  /**
   * Constructor injection of the service dependency.
   * This makes the dependency required and easy to test.
   */
  public AdminController(AdminFlightService adminFlightService) {
    this.adminFlightService = adminFlightService;
  }

  /**
   * GET /admin/dashboard
   * Returns the admin dashboard view.
   */
  @GetMapping("/dashboard")
  public String dashboard() {
    return "admin/adminDashboard";
  }

  /**
   * Adds common model attributes for all handler methods in this controller.
   * Runs before each request handler to populate admin identity (from Principal)
   * and admin email (from HttpSession) for use in views/templates.
   */
  @ModelAttribute
  public void addAdminAttrs(Model model, Principal principal, HttpSession session) {
    String identity = (principal != null ? principal.getName() : null);
    model.addAttribute("adminIdentity", identity);

    String email = (String) session.getAttribute("adminEmail");
    model.addAttribute("adminEmail", email);
  }

  /**
   * GET /admin/flights/new
   * Shows the "add flight" form page and initializes an empty form-backing object.
   */
  @GetMapping("/flights/new")
  public String addFlightPage(Model model) {
    model.addAttribute("addFlightForm", new AddFlightForm());
    return "admin/addflight";
  }

  /**
   * POST /admin/flights/new
   * Validates the submitted flight form; if validation fails, re-renders the form.
   * If valid, delegates creation to the service and redirects to the dashboard.
   */
  @PostMapping("/flights/new")
  public String addFlightSubmit(
      @Valid @ModelAttribute("addFlightForm") AddFlightForm form,
      BindingResult br
  ) {
    // If Bean Validation found errors, return the same view to display messages.
    if (br.hasErrors()) return "admin/addflight";

    // Create the flight using the service layer.
    adminFlightService.createFlight(form);

    // Redirect to avoid duplicate form submissions on browser refresh (PRG pattern).
    return "redirect:/admin/dashboard";
  }

  /**
   * GET /admin/flights?tab=upcoming|completed
   * Shows booked journeys in a "view flights" page.
   * - Normalizes the tab parameter to either "upcoming" (default) or "completed".
   * - Adds counts and rows to the model for rendering.
   */
  @GetMapping("/flights")
  public String viewFlights(@RequestParam(defaultValue = "upcoming") String tab, Model model) {

    // Normalize tab to accepted values to avoid unexpected inputs.
    String normalized = "completed".equalsIgnoreCase(tab) ? "completed" : "upcoming";
    model.addAttribute("tab", normalized);

    // Current date for UI display (e.g., highlighting upcoming/completed).
    model.addAttribute("currentDate", java.time.LocalDate.now().toString());

    // Counts for UI badges/tabs.
    model.addAttribute("upcomingCount", adminFlightService.countBookedJourneys("upcoming"));
    model.addAttribute("completedCount", adminFlightService.countBookedJourneys("completed"));

    // Data rows to render in the table.
    model.addAttribute("rows", adminFlightService.getBookedJourneys(normalized));

    return "admin/viewflights";
  }

}
