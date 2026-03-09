
package com.deloitte.spring.service;

import com.deloitte.spring.dao.UserDAO;
import com.deloitte.spring.dto.LoginRequestDTO;
import com.deloitte.spring.dto.SignupRequestDTO;
import com.deloitte.spring.dto.UserResponseDTO;
import com.deloitte.spring.exception.UserAlreadyExistsException;
import com.deloitte.spring.exception.UserNotFoundException;
import com.deloitte.spring.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserDAO userRepository;
  private final PasswordEncoder passwordEncoder;

  public AuthService(UserDAO userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public UserResponseDTO signup(SignupRequestDTO req) {
    if (req == null) throw new IllegalArgumentException("Signup request is required");
    if (req.getEmail() == null || req.getEmail().trim().isEmpty()) throw new IllegalArgumentException("Email is required");
    if (req.getPassword() == null || req.getPassword().isEmpty()) throw new IllegalArgumentException("Password is required");
    if (req.getRole() == null || req.getRole().trim().isEmpty()) throw new IllegalArgumentException("Role is required");

    String email = req.getEmail().trim();

    if (userRepository.emailExists(email)) {
      throw new UserAlreadyExistsException("Email already exists");
    }

    User u = new User();
    u.setEmail(email);
    u.setPassword(passwordEncoder.encode(req.getPassword())); // store hash (BCrypt/Argon2 via bean)
    u.setRole(req.getRole().trim());

    userRepository.insert(u);

    UserResponseDTO res = new UserResponseDTO();
    res.setSuccess(true);
    res.setMessage(null);
    res.setEmail(u.getEmail());
    res.setRole(u.getRole());
    res.setUserId(u.getUserId());
    return res;
  }

  public UserResponseDTO login(LoginRequestDTO req) {
    if (req == null) throw new IllegalArgumentException("Login request is required");
    if (req.getEmail() == null || req.getEmail().trim().isEmpty()) throw new IllegalArgumentException("Email is required");
    if (req.getPassword() == null) throw new IllegalArgumentException("Password is required");

    String email = req.getEmail().trim();
    User u = userRepository.findByEmail(email);

    // Do not reveal whether email exists
    if (u == null || u.getPassword() == null || !passwordEncoder.matches(req.getPassword(), u.getPassword())) {
      throw new UserNotFoundException("Invalid email or password");
    }

    UserResponseDTO res = new UserResponseDTO();
    res.setSuccess(true);
    res.setMessage(null);
    res.setUserId(u.getUserId());
    res.setEmail(u.getEmail());
    res.setRole(u.getRole());
    return res;
  }
}
