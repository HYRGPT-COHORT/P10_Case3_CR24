<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Admin Dashboard" />
<c:set var="activeAdminPage" value="dashboard" />
<c:set var="pageCss" value="/resources/css/admin.css" />
<c:set var="extraCssLinks" value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<!DOCTYPE html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>

<body>
  <%@ include file="/WEB-INF/views/fragments/admin-navbar.jspf" %>

  <main class="container my-4">
    <div class="mb-3">
      <h3 class="fw-bold mb-1"><i class="fa-solid fa-shield-halved me-2 text-secondary"></i>Admin Dashboard</h3>
      <div class="text-secondary">
        Welcome, <span class="metric"><c:out value="${sessionScope.AUTH_USER.email}" /></span>!
      </div>
    </div>

    <div class="row g-3 mb-4">
      <div class="col-md-6">
        <div class="card card-soft">
          <div class="card-body d-flex justify-content-between align-items-center">
            <div>
              <div class="text-secondary">Total Flights</div>
              <div class="fs-3 fw-bold"><c:out value="${stats.totalFlights}" /></div>
            </div>
            <i class="fa-solid fa-plane text-secondary fs-2"></i>
          </div>
        </div>
      </div>

      <div class="col-md-6">
        <div class="card card-soft">
          <div class="card-body d-flex justify-content-between align-items-center">
            <div>
              <div class="text-secondary">Upcoming Flights</div>
              <div class="fs-3 fw-bold"><c:out value="${stats.upcomingFlights}" /></div>
            </div>
            <i class="fa-regular fa-calendar text-secondary fs-2"></i>
          </div>
        </div>
      </div>
    </div>

    <h5 class="fw-bold mb-3"><i class="fa-solid fa-plane-departure me-2 text-secondary"></i>Flight Management</h5>

    <div class="row g-4">
      <div class="col-md-6">
        <div class="card card-soft">
          <div class="card-body text-center p-4">
            <div class="icon-circle"><i class="fa-solid fa-plus"></i></div>
            <h5 class="fw-bold">Add New Flight</h5>
            <p class="text-secondary mb-3">Create new flight routes and schedules for your airline.</p>
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/admin/flights/new">
              <i class="fa-solid fa-plus me-2"></i>Add Flight
            </a>
          </div>
        </div>
      </div>

      <div class="col-md-6">
        <div class="card card-soft">
          <div class="card-body text-center p-4">
            <div class="icon-circle green"><i class="fa-solid fa-list"></i></div>
            <h5 class="fw-bold">View Flights</h5>
            <p class="text-secondary mb-3">View and manage all existing flight schedules and journeys.</p>
            <a class="btn btn-success" href="${pageContext.request.contextPath}/admin/flights?tab=upcoming">
              <i class="fa-solid fa-list me-2"></i>View Flights
            </a>
          </div>
        </div>
      </div>
    </div>
  </main>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>