
package com.deloitte.spring.dao.Impl;

import com.deloitte.spring.dao.BookingDAO;
import com.deloitte.spring.model.BookingRow;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.List;

@Repository
public class BookingDAOImpl implements BookingDAO {

  private final JdbcTemplate jdbc;

  @Value("${bookingrepo.sql.sumBookedSeats}")
  private String sqlSumBookedSeats;

  @Value("${bookingrepo.sql.insertBooking}")
  private String sqlInsertBooking;

  @Value("${bookingrepo.sql.findByUserId}")
  private String sqlFindByUserId;

  @Value("${bookingrepo.sql.cancelBookingForUser}")
  private String sqlCancelBookingForUser;

  public BookingDAOImpl(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  @Override
  public int sumBookedSeats(Long flightId, LocalDate journeyDate) {
    Integer v = jdbc.queryForObject(
        sqlSumBookedSeats,
        Integer.class,
        flightId, Date.valueOf(journeyDate)
    );
    return (v == null) ? 0 : v;
  }

  @Override
  public long insertBooking(LocalDate bookingDate,
                            LocalDate journeyDate,
                            int seats,
                            double totalPrice,
                            String status,
                            Long flightId,
                            Long userId) {

    KeyHolder kh = new GeneratedKeyHolder();

    jdbc.update(con -> {
      PreparedStatement ps = con.prepareStatement(sqlInsertBooking, new String[]{"booking_id"});
      ps.setDate(1, Date.valueOf(bookingDate));
      ps.setDate(2, Date.valueOf(journeyDate));
      ps.setInt(3, seats);
      ps.setDouble(4, totalPrice);
      ps.setString(5, status);
      ps.setLong(6, flightId);
      ps.setLong(7, userId);
      return ps;
    }, kh);

    Number key = kh.getKey();
    return (key == null) ? 0L : key.longValue();
  }

  @Override
  public List<BookingRow> findByUserId(Long userId) {
    return jdbc.query(
        sqlFindByUserId,
        (rs, i) -> {
          BookingRow b = new BookingRow();
          b.setBookingId(rs.getLong("booking_id"));

          java.sql.Date bd = rs.getDate("booking_date");
          b.setBookingDate(bd == null ? null : bd.toLocalDate());

          java.sql.Date jd = rs.getDate("journey_date");
          b.setJourneyDate(jd == null ? null : jd.toLocalDate());

          b.setSeats(rs.getInt("seats"));
          b.setTotalPrice(rs.getDouble("total_price"));
          b.setStatus(rs.getString("status"));
          b.setFlightId(rs.getLong("flight_id"));
          b.setUserId(rs.getLong("user_id"));
          return b;
        },
        userId
    );
  }

  @Override
  public int cancelBookingForUser(Long bookingId, Long userId) {
    return jdbc.update(sqlCancelBookingForUser, bookingId, userId);
  }
}
