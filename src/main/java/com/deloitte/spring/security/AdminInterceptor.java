
package com.deloitte.spring.security;

import com.deloitte.spring.controller.AuthController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

public class AdminInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
    HttpSession session = req.getSession(false);

    String role = (session == null) ? "" : (String) session.getAttribute(AuthController.SESSION_ROLE);
    role = (role == null) ? "" : role.trim();

    if ("ADMIN".equalsIgnoreCase(role) || "ROLE_ADMIN".equalsIgnoreCase(role)) return true;

    
    String ctx = req.getContextPath();
    String path = req.getRequestURI().substring(ctx.length());
    String qs = req.getQueryString();
    String target = (qs == null) ? path : (path + "?" + qs);

    HttpSession s2 = req.getSession(true);
    s2.setAttribute(AuthController.REDIRECT_AFTER_LOGIN, target);

    res.sendRedirect(ctx + "/login");
    return false;
  }
}
