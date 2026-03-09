
package com.deloitte.spring.Service;

import com.deloitte.spring.dao.UserDAO;
import com.deloitte.spring.dto.LoginRequestDTO;
import com.deloitte.spring.dto.SignupRequestDTO;
import com.deloitte.spring.exception.UserAlreadyExistsException;
import com.deloitte.spring.exception.UserNotFoundException;
import com.deloitte.spring.model.User;
import com.deloitte.spring.service.AuthService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

  @Mock private UserDAO userRepository;
  @Mock private PasswordEncoder passwordEncoder;

  @InjectMocks private AuthService authService;

  @Test
  void signup_existingEmail_throwsUserAlreadyExistsException() {
    SignupRequestDTO req = new SignupRequestDTO();
    req.setEmail("test@example.com");
    req.setPassword("pw123");
    req.setRole("USER");

    when(userRepository.emailExists("test@example.com")).thenReturn(true);

    assertThrows(UserAlreadyExistsException.class, () -> authService.signup(req));
    verifyNoInteractions(passwordEncoder); // encoder shouldn't be used
  }

  @Test
  void login_wrongPassword_throwsUserNotFoundException() {
    LoginRequestDTO req = new LoginRequestDTO();
    req.setEmail("test@example.com");
    req.setPassword("wrong");

    User u = new User();
    u.setEmail("test@example.com");
    u.setPassword("$2b$12$someBcryptHashValueHere................................"); // stored hash placeholder

    when(userRepository.findByEmail("test@example.com")).thenReturn(u);
    when(passwordEncoder.matches("wrong", u.getPassword())).thenReturn(false);

    assertThrows(UserNotFoundException.class, () -> authService.login(req));
  }
}
