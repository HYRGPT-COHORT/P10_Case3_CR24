
package com.deloitte.spring.controller;

import java.util.List;

import javax.validation.Valid;

import com.deloitte.spring.dao.FlightDAO;
import com.deloitte.spring.exception.FlightNotFoundException;
import com.deloitte.spring.model.Flight;
import com.deloitte.spring.web.form.FlightSearchForm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * HomeController
 * Handles the public home page and flight search flow.
 * Renders the "home" view both for initial load and for search results.
 */
@Controller
public class HomeController {

  /**
   * DAO/repository used to query flight data (e.g., search by route).
   */
  private final FlightDAO flightRepository;

  /**
   * Constructor injection for the flight repository dependency.
   */
  public HomeController(FlightDAO flightRepository) {
    this.flightRepository = flightRepository;
  }

  /**
   * GET /
   * Displays the home page.
   * Ensures a flightSearchForm exists in the model so the view can bind inputs.
   */
  @GetMapping("/")
  public String home(Model model) {
    if (!model.containsAttribute("flightSearchForm")) {
      model.addAttribute("flightSearchForm", new FlightSearchForm());
    }
    return "home";
  }

  /**
   * GET /flights/search
   * Displays the search page (reuses the same "home" view/template).
   * Initializes the flightSearchForm model attribute if it is not already present.
   */
  @GetMapping("/flights/search")
  public String searchPage(Model model) {
    if (!model.containsAttribute("flightSearchForm")) {
      // Equivalent to "new FlightSearchForm()" but written with a fully-qualified name.
      model.addAttribute("flightSearchForm", new com.deloitte.spring.web.form.FlightSearchForm());
    }
    return "home";
  }

  /**
   * POST /flights/search
   * Processes the flight search submission:
   * - validates the form inputs
   * - queries flights by origin/destination
   * - if no flights found: throws FlightNotFoundException (typically handled by @ControllerAdvice)
   * - if flights found: adds them to the model and re-renders "home" with results
   */
  @PostMapping("/flights/search")
  public String search(@Valid @ModelAttribute("flightSearchForm") FlightSearchForm form,
                       BindingResult br,
                       Model model) {
    // If Bean Validation fails, re-render the page and display errors.
    if (br.hasErrors()) return "home";

    // Query flights matching the requested route.
    List<Flight> flights = flightRepository.search(form.getFrom(), form.getTo());

    // If no results, raise an exception (expected to map to an error view/message).
    if (flights == null || flights.isEmpty()) {
      throw new FlightNotFoundException("Flight not found");
    }

    // Add results to the model so the view can display them.
    model.addAttribute("flights", flights);
    return "home";
  }

}
