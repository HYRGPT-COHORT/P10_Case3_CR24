
package com.deloitte.spring.dao;

import com.deloitte.spring.model.User;

public interface UserDAO {
  boolean emailExists(String email);
  void insert(User user);
  User findByEmail(String email);
  User authenticate(String email, String rawPassword);
}
