<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="My Dashboard" />
<c:set var="activePage" value="dashboard" />

<!doctype html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>
<body class="bg-light">

<%@ include file="/WEB-INF/views/fragments/navbar.jspf" %>

<div class="container py-4">
  <h3 class="mb-1">My Dashboard</h3>
  <div class="text-muted mb-4">Welcome, <b><c:out value="${userEmail}" /></b>!</div>

  <div class="row g-3">
    <div class="col-md-6">
      <div class="card shadow-sm">
        <div class="card-body">
          <h5 class="card-title">My Bookings</h5>
          <p class="text-muted mb-3">View your flight bookings.</p>
          <a class="btn btn-primary" href="${pageContext.request.contextPath}/user/bookings">View My Bookings</a>
        </div>
      </div>
    </div>
    <div class="col-md-6">
      <div class="card shadow-sm">
        <div class="card-body">
          <h5 class="card-title">Search Flights</h5>
          <p class="text-muted mb-3">Find flights and book.</p>
          <a class="btn btn-success" href="${pageContext.request.contextPath}/flights/search">Find Flights</a>
        </div>
      </div>
    </div>
  </div>
</div>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
</body>
</html>