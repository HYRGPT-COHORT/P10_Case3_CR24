<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="pageTitle" value="View Flights" />
<c:set var="activeAdminPage" value="viewFlights" />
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
    <div class="d-flex align-items-center justify-content-between mb-3">
      <div>
        <h3 class="fw-bold mb-1">
          <i class="fa-solid fa-plane-up me-2 text-secondary"></i>Flight Journey Status
        </h3>
        <div class="text-secondary">Track upcoming and completed journeys.</div>
      </div>

      <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/admin/dashboard">
        <i class="fa-solid fa-arrow-left me-2"></i>Back to Dashboard
      </a>
    </div>

    <div class="card card-soft mb-3">
      <div class="card-body py-3">
        <div class="d-flex align-items-center gap-2">
          <i class="fa-regular fa-calendar text-secondary"></i>
          <div class="text-secondary">Current Date:</div>
          <div class="metric">
            <c:choose>
              <c:when test="${not empty currentDate}">
                <c:out value="${currentDate}"/>
              </c:when>
              <c:otherwise>
                <fmt:formatDate value="<%= new java.util.Date() %>" pattern="yyyy-MM-dd"/>
              </c:otherwise>
            </c:choose>
          </div>
        </div>
      </div>
    </div>

    <div class="d-flex gap-2 mb-2">
      <a class="text-decoration-none"
         href="${pageContext.request.contextPath}/admin/flights?tab=upcoming">
        <div class="tab-pill ${tab=='upcoming' ? 'active' : ''}">
          <i class="fa-regular fa-clock me-2"></i>Upcoming Journeys
          <span class="badge rounded-pill ms-2 badge-chip">
            <c:out value="${upcomingCount != null ? upcomingCount : 0}"/>
          </span>
        </div>
      </a>

      <a class="text-decoration-none"
         href="${pageContext.request.contextPath}/admin/flights?tab=completed">
        <div class="tab-pill ${tab=='completed' ? 'active' : ''}">
          <i class="fa-regular fa-circle-check me-2"></i>Completed Journeys
          <span class="badge rounded-pill ms-2 badge-chip green">
            <c:out value="${completedCount != null ? completedCount : 0}"/>
          </span>
        </div>
      </a>
    </div>

    <div class="card card-soft">
      <div class="card-header bg-white border-0 pt-3">
        <h6 class="fw-bold mb-0">
          <i class="fa-solid fa-list me-2 text-secondary"></i>
          <c:out value="${tab=='completed' ? 'Completed Journeys' : 'Upcoming Journeys'}"/>
        </h6>
      </div>

      <div class="card-body pt-2">
        <div class="table-responsive">
          <table class="table align-middle mb-0">
            <thead>
              <tr>
                <th style="min-width:140px;">Flight Number</th>
                <th style="min-width:140px;">Journey Date</th>
                <th style="min-width:150px;">Total Passengers</th>
                <th style="min-width:140px;">Total Bookings</th>
                <th style="min-width:140px;">Total Revenue</th>
                <c:if test="${tab=='upcoming'}">
                  <th style="min-width:160px;">Days Until Journey</th>
                </c:if>
              </tr>
            </thead>

            <tbody>
              <c:if test="${empty rows}">
                <tr>
                  <td colspan="${tab=='upcoming' ? 6 : 5}" class="text-center text-secondary py-4">
                    No booked journeys found.
                  </td>
                </tr>
              </c:if>

              <c:forEach var="r" items="${rows}">
                <tr>
                  <td><span class="pill-flight"><c:out value="${r.flightNumber}"/></span></td>
                  <td><c:out value="${r.journeyDate}"/></td>

                  <td>
                    <span class="badge rounded-pill text-bg-primary">
                      <i class="fa-solid fa-users me-1"></i>
                      <c:out value="${r.totalPassengers}"/>
                    </span>
                  </td>

                  <td>
                    <span class="badge rounded-pill text-bg-secondary">
                      <c:out value="${r.totalBookings}"/>
                    </span>
                  </td>

                  <td class="fw-semibold" style="color:#046E38;">
                    ₹<fmt:formatNumber value="${r.totalRevenue}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                  </td>

                  <c:if test="${tab=='upcoming'}">
                    <td class="text-secondary"><c:out value="${r.daysUntilJourney}"/> days</td>
                  </c:if>
                </tr>
              </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </main>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>