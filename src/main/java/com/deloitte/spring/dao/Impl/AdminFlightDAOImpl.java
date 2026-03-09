
package com.deloitte.spring.dao.Impl;

import com.deloitte.spring.dao.AdminFlightDAO;
import com.deloitte.spring.dto.AdminJourneySummaryRowDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Repository
public class AdminFlightDAOImpl implements AdminFlightDAO {

  private final JdbcTemplate jdbcTemplate;

  @Value("${adminflightdao.sql.insertFlight}")
  private String sqlInsertFlight;

  @Value("${adminflightdao.sql.findBookedJourneySummary.upcoming}")
  private String sqlFindBookedJourneySummaryUpcoming;

  @Value("${adminflightdao.sql.findBookedJourneySummary.completed}")
  private String sqlFindBookedJourneySummaryCompleted;

  @Value("${adminflightdao.sql.countBookedJourneySummary.upcoming}")
  private String sqlCountBookedJourneySummaryUpcoming;

  @Value("${adminflightdao.sql.countBookedJourneySummary.completed}")
  private String sqlCountBookedJourneySummaryCompleted;

  public AdminFlightDAOImpl(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public void insertFlight(String flightNumber,
                           String source,
                           String destination,
                           String departureTime,
                           String arrivalTime,
                           int capacity,
                           double pricePerSeat) {

    jdbcTemplate.update(
        sqlInsertFlight,
        flightNumber, source, destination, departureTime, arrivalTime, capacity, pricePerSeat
    );
  }

  @Override
  public List<AdminJourneySummaryRowDTO> findBookedJourneySummary(boolean upcoming) {
    String sql = upcoming ? sqlFindBookedJourneySummaryUpcoming : sqlFindBookedJourneySummaryCompleted;
    Date today = Date.valueOf(LocalDate.now());

    return jdbcTemplate.query(sql, new Object[]{today, today}, (rs, rowNum) -> {
      AdminJourneySummaryRowDTO r = new AdminJourneySummaryRowDTO();
      r.setFlightNumber(rs.getString("flight_number"));
      r.setJourneyDate(rs.getDate("journey_date"));
      r.setTotalPassengers(rs.getInt("total_passengers"));
      r.setTotalBookings(rs.getInt("total_bookings"));
      r.setTotalRevenue(rs.getDouble("total_revenue"));
      r.setDaysUntilJourney(rs.getInt("days_until"));
      return r;
    });
  }

  @Override
  public int countBookedJourneySummary(boolean upcoming) {
    String sql = upcoming ? sqlCountBookedJourneySummaryUpcoming : sqlCountBookedJourneySummaryCompleted;
    Date today = Date.valueOf(LocalDate.now());

    Integer count = jdbcTemplate.queryForObject(sql, new Object[]{today}, Integer.class);
    return count == null ? 0 : count;
  }
}
