
package com.deloitte.spring.controller;

import com.deloitte.spring.dto.UserResponseDTO;
import com.deloitte.spring.exception.GlobalExceptionHandler;
import com.deloitte.spring.exception.UserAlreadyExistsException;
import com.deloitte.spring.exception.UserNotFoundException;
import com.deloitte.spring.service.AuthService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

  private MockMvc mvc;

  @Mock
  private AuthService authService;

  @InjectMocks
  private AuthController controller;

  @BeforeEach
  void setUp() {
    mvc = MockMvcBuilders
        .standaloneSetup(controller)
        .setControllerAdvice(new GlobalExceptionHandler())
        .build();
  }

  @Test
  void signup_success_redirectsToLogin() throws Exception {
    UserResponseDTO ok = new UserResponseDTO();
    ok.setSuccess(true);
    when(authService.signup(any())).thenReturn(ok);

    mvc.perform(post("/signup")
            .param("email", "test@example.com")
            .param("password", "pw12345") // 6+ chars
            .param("role", "User"))       // must match Admin|User
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));
  }

  @Test
  void signup_duplicateEmail_rendersUserAlreadyExistsErrorPage() throws Exception {
    when(authService.signup(any()))
        .thenThrow(new UserAlreadyExistsException("Email already exists"));

    mvc.perform(post("/signup")
            .param("email", "test@example.com")
            .param("password", "pw12345") // 6+ chars
            .param("role", "User"))       // must match Admin|User
        .andExpect(status().isOk())
        .andExpect(view().name("errors/user-already-exists"))
        .andExpect(model().attribute("message", "Email already exists"))
        .andExpect(model().attribute("path", "/signup"));
  }

  @Test
  void login_invalidCredentials_rendersUserNotFoundErrorPage() throws Exception {
    when(authService.login(any()))
        .thenThrow(new UserNotFoundException("Invalid email or password"));

    mvc.perform(post("/login")
            .param("email", "test@example.com")
            .param("password", "wrongpw")) // use 6+ to avoid any @Size
        .andExpect(status().isOk())
        .andExpect(view().name("errors/user-not-found"))
        .andExpect(model().attribute("message", "Invalid email or password"))
        .andExpect(model().attribute("path", "/login"));
  }
}
