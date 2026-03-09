<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:set var="pageTitle" value="Login" />
<c:set var="pageCss" value="/resources/css/auth.css" />
<c:set var="activePublicPage" value="login" />
<c:set var="extraCssLinks" value='<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">' />

<!doctype html>
<html lang="en">
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>

<body>
  <%@ include file="/WEB-INF/views/fragments/public-navbar.jspf" %>

  <div class="auth-wrap">
    <div class="container">
      <div class="card auth-card">
        <div class="card-header">
          <div class="auth-title"><i class="bi bi-box-arrow-in-right"></i> Login</div>
        </div>

        <div class="card-body">
          <c:if test="${not empty loginError}">
            <div class="alert alert-danger py-2 mb-3" role="alert">
              <c:out value="${loginError}"/>
            </div>
          </c:if>

          <form:form modelAttribute="loginForm" method="post" action="${pageContext.request.contextPath}/login">
            <div class="mb-3">
              <label class="form-label">Email</label>
              <form:input path="email" cssClass="form-control" placeholder="Enter your email"/>
              <div class="field-error"><form:errors path="email"/></div>
            </div>

            <div class="mb-3">
              <label class="form-label">Password</label>
              <form:password path="password" cssClass="form-control" placeholder="Enter your password"/>
              <div class="field-error"><form:errors path="password"/></div>
            </div>

            <button type="submit" class="btn btn-gradient w-100">
              <i class="bi bi-box-arrow-in-right me-2"></i>Login
            </button>
          </form:form>

          <div class="text-center mt-3">
            <span class="text-muted">Don't have an account?</span>
            <a href="${pageContext.request.contextPath}/signup">Sign up here</a>
          </div>
        </div>
      </div>
    </div>
  </div>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>