<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:set var="pageTitle" value="Sign Up" />
<c:set var="pageCss" value="/resources/css/home.css" />
<c:set var="activeHomePage" value="home" />
<c:set var="extraCssLinks" value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<!DOCTYPE html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>

<body>
  <%-- Reuse the same role-aware home navbar for consistency --%>
  <%@ include file="/WEB-INF/views/fragments/home-navbar.jspf" %>

  <main class="container my-5">
    <div class="row justify-content-center">
      <div class="col-md-8 col-lg-6 col-xl-5">
        <div class="card card-soft">
          <div class="card-header bg-white border-0 pt-3">
            <h5 class="fw-bold mb-0">
              <i class="fa-solid fa-user-plus me-2 text-secondary"></i>Sign Up
            </h5>
          </div>

          <div class="card-body">
            <c:if test="${not empty signupError}">
              <div class="alert alert-danger py-2 mb-3" role="alert">
                <i class="fa-solid fa-triangle-exclamation me-2"></i>
                <c:out value="${signupError}"/>
              </div>
            </c:if>

            <form:form modelAttribute="signupForm" method="post" action="${pageContext.request.contextPath}/signup">
              <div class="mb-3">
                <label class="form-label">Email</label>
                <form:input path="email" cssClass="form-control" placeholder="Enter your email"/>
                <div class="error"><form:errors path="email"/></div>
              </div>

              <div class="mb-3">
                <label class="form-label">Password</label>
                <form:password path="password" cssClass="form-control" placeholder="Enter your password"/>
                <div class="error"><form:errors path="password"/></div>
              </div>

              <div class="mb-3">
                <label class="form-label">Role</label>
                <form:select path="role" cssClass="form-select">
                  <form:option value="" label="-- Select Role --"/>
                  <form:option value="Admin" label="Admin"/>
                  <form:option value="User" label="User"/>
                </form:select>
                <div class="error"><form:errors path="role"/></div>
              </div>

              <button type="submit" class="btn btn-primary text-white btn-wide w-100">
                <i class="fa-solid fa-user-plus me-2"></i>Sign Up
              </button>
            </form:form>

            <hr class="my-3"/>

            <div class="text-center small text-secondary">
              Already have an account?
              <a href="${pageContext.request.contextPath}/login">Login here</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </main>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>