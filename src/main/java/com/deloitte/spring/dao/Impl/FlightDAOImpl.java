
package com.deloitte.spring.dao.Impl;

import com.deloitte.spring.dao.FlightDAO;
import com.deloitte.spring.model.Flight;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FlightDAOImpl implements FlightDAO {

  private final JdbcTemplate jdbcTemplate;

  @Value("${flightrepo.sql.search}")
  private String sqlSearch;

  @Value("${flightrepo.sql.findById}")
  private String sqlFindById;

  public FlightDAOImpl(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  private final RowMapper<Flight> mapper = (rs, rowNum) -> {
    Flight f = new Flight();
    f.setFlightId(rs.getLong("flight_id"));
    f.setFlightNumber(rs.getString("flight_number"));
    f.setSource(rs.getString("source"));
    f.setDestination(rs.getString("destination"));
    f.setDepartureTime(rs.getString("departure_time"));
    f.setArrivalTime(rs.getString("arrival_time"));
    f.setPricePerSeat(rs.getDouble("price_per_seat"));
    f.setCapacity(rs.getInt("capacity"));
    return f;
  };

  @Override
  public List<Flight> search(String source, String destination) {
    return jdbcTemplate.query(sqlSearch, mapper, source.trim(), destination.trim());
  }

  @Override
  public Flight findById(Long flightId) {
    try {
      return jdbcTemplate.queryForObject(sqlFindById, mapper, flightId);
    } catch (EmptyResultDataAccessException ex) {
      return null;
    }
  }
}
