
package com.deloitte.spring.dao.Impl;

import com.deloitte.spring.dao.UserDAO;
import com.deloitte.spring.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDAOImpl implements UserDAO {

  private final JdbcTemplate jdbcTemplate;

  @Value("${userrepo.sql.emailExists}")
  private String sqlEmailExists;

  @Value("${userrepo.sql.insert}")
  private String sqlInsert;

  @Value("${userrepo.sql.findByEmail}")
  private String sqlFindByEmail;

  public UserDAOImpl(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public boolean emailExists(String email) {
    Integer count = jdbcTemplate.queryForObject(sqlEmailExists, Integer.class, safeTrim(email));
    return count != null && count > 0;
  }

  @Override
  public void insert(User user) {
    jdbcTemplate.update(
        sqlInsert,
        safeTrim(user.getEmail()),
        user.getPassword(),
        user.getRole()
    );
  }

  @Override
  public User findByEmail(String email) {
    try {
      return jdbcTemplate.queryForObject(sqlFindByEmail, (rs, rowNum) -> {
        User u = new User();
        u.setUserId(rs.getLong("user_id"));
        u.setEmail(rs.getString("email"));
        u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role"));
        return u;
      }, safeTrim(email));
    } catch (EmptyResultDataAccessException ex) {
      return null;
    }
  }

  @Override
  public User authenticate(String email, String rawPassword) {
    User u = findByEmail(email);
    if (u == null) return null;
    if (rawPassword == null || !rawPassword.equals(u.getPassword())) return null;
    return u;
  }

  private String safeTrim(String s) {
    return (s == null) ? null : s.trim();
  }
}
