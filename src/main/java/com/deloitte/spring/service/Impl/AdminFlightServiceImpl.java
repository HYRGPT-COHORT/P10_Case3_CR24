
package com.deloitte.spring.service.Impl;

import com.deloitte.spring.dao.AdminFlightDAO;
import com.deloitte.spring.dto.AdminJourneySummaryRowDTO;
import com.deloitte.spring.service.AdminFlightService;
import com.deloitte.spring.web.form.AddFlightForm;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for admin flight operations.
 * Delegates persistence and query logic to {@link AdminFlightDAO}.
 */
@Service
public class AdminFlightServiceImpl implements AdminFlightService {

  private final AdminFlightDAO dao;

  /**
   * This constructor is to initialize AdminFlightServiceImpl with AdminFlightDao.
   * @param dao DAO for admin flight operations
   */
  public AdminFlightServiceImpl(AdminFlightDAO dao) {
    this.dao = dao;
  }

  /**
   * This method is to create a new flight record using the submitted form.
   * @param f add-flight form payload
   * @throws IllegalArgumentException if form is null
   */
  @Override
  public void createFlight(AddFlightForm f) {
    if (f == null) throw new IllegalArgumentException("AddFlightForm is required");

    dao.insertFlight(
        f.getFlightNumber(),
        f.getSource(),
        f.getDestination(),
        f.getDepartureTime(),
        f.getArrivalTime(),
        f.getCapacity(),
        f.getPricePerSeat()
    );
  }

  /**
   * This method is to fetch booked journey summary for the selected tab.
   * Default behavior: any tab other than "completed" is treated as "upcoming".
   *
   * @param tab tab name (e.g., "upcoming" or "completed")
   * @return list of journey summary rows
   */
  @Override
  public List<AdminJourneySummaryRowDTO> getBookedJourneys(String tab) {
    boolean upcoming = (tab == null || !"completed".equalsIgnoreCase(tab));
    return dao.findBookedJourneySummary(upcoming);
  }

  /**
   * This method is to count booked journey summary rows for the selected tab.
   * Default behavior: any tab other than "completed" is treated as "upcoming".
   *
   * @param tab tab name (e.g., "upcoming" or "completed")
   * @return count of rows
   */
  @Override
  public int countBookedJourneys(String tab) {
    boolean upcoming = (tab == null || !"completed".equalsIgnoreCase(tab));
    return dao.countBookedJourneySummary(upcoming);
  }
}
