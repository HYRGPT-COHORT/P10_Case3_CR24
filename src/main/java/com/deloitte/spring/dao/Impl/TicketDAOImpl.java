
package com.deloitte.spring.dao.Impl;

import com.deloitte.spring.dao.TicketDAO;
import com.deloitte.spring.model.TicketRow;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Repository
public class TicketDAOImpl implements TicketDAO {

  private final JdbcTemplate jdbc;

  @Value("${ticketrepo.sql.countTicketsForFlightDate}")
  private String sqlCountTicketsForFlightDate;

  @Value("${ticketrepo.sql.insertTicket}")
  private String sqlInsertTicket;

  @Value("${ticketrepo.sql.findByBookingForUser}")
  private String sqlFindByBookingForUser;

  @Value("${ticketrepo.sql.cancelTicketsByBooking}")
  private String sqlCancelTicketsByBooking;

  public TicketDAOImpl(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  @Override
  public int countTicketsForFlightDate(Long flightId, LocalDate journeyDate) {
    Integer v = jdbc.queryForObject(
        sqlCountTicketsForFlightDate,
        Integer.class,
        flightId, Date.valueOf(journeyDate)
    );
    return (v == null) ? 0 : v;
  }

  @Override
  public void insertTicket(String passengerName,
                           String gender,
                           int age,
                           LocalDate journeyDate,
                           String seatNo,
                           long bookingId,
                           String status) {

    jdbc.update(
        sqlInsertTicket,
        passengerName, gender, age, Date.valueOf(journeyDate), seatNo, bookingId, status
    );
  }

  @Override
  public List<TicketRow> findByBookingForUser(Long bookingId, Long userId) {
    return jdbc.query(
        sqlFindByBookingForUser,
        (rs, i) -> {
          TicketRow t = new TicketRow();
          t.setPnrNo(rs.getLong("pnr_no"));
          t.setPassengerName(rs.getString("passenger_name"));
          t.setGender(rs.getString("gender"));
          t.setAge(rs.getInt("age"));

          java.sql.Date jd = rs.getDate("journey_date");
          t.setJourneyDate(jd == null ? null : jd.toLocalDate());

          t.setSeatNo(rs.getString("seat_no"));
          t.setBookingId(rs.getLong("booking_id"));
          t.setStatus(rs.getString("status"));
          return t;
        },
        bookingId, userId
    );
  }

  @Override
  public int cancelTicketsByBooking(Long bookingId) {
    return jdbc.update(sqlCancelTicketsByBooking, bookingId);
  }
}
