<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="My Tickets" />
<c:set var="activePage" value="bookings" />

<!doctype html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>
<body class="bg-light">

<%@ include file="/WEB-INF/views/fragments/navbar.jspf" %>

<div class="container py-4">
  <div class="d-flex align-items-center justify-content-between mb-3">
    <div>
      <h3 class="mb-0">My Tickets</h3>
      <div class="text-muted">Booking ID: <b><c:out value="${bookingId}" /></b></div>
    </div>
    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/user/bookings">Back</a>
  </div>

  <div class="row g-3">
    <c:forEach var="t" items="${tickets}">
      <div class="col-md-6">
        <div class="card shadow-sm">
          <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
            <div>Flight Ticket</div>
            <span class="badge text-bg-light">PNR: <c:out value="${t.pnrNo}" /></span>
          </div>

          <div class="card-body">
            <h6 class="text-primary mb-2">Passenger Information</h6>
            <div class="row">
              <div class="col-6"><div class="text-muted">Name</div><div><c:out value="${t.passengerName}" /></div></div>
              <div class="col-6"><div class="text-muted">Age</div><div><c:out value="${t.age}" /> years</div></div>
              <div class="col-6 mt-2"><div class="text-muted">Gender</div><div><c:out value="${t.gender}" /></div></div>
            </div>

            <hr/>

            <h6 class="text-primary mb-2">Travel Information</h6>
            <div class="row">
              <div class="col-6"><div class="text-muted">Journey Date</div><div><c:out value="${t.journeyDate}" /></div></div>
              <div class="col-6"><div class="text-muted">Seat Number</div><div><span class="badge text-bg-primary"><c:out value="${t.seatNo}" /></span></div></div>
            </div>

            <hr/>

            <h6 class="text-primary mb-2">Booking Details</h6>
            <div class="row">
              <div class="col-6"><div class="text-muted">Booking ID</div><div>#<c:out value="${t.bookingId}" /></div></div>
              <div class="col-6">
                <div class="text-muted">Status</div>
                <div>
                  <c:choose>
                    <c:when test="${t.status == 'CONFIRMED'}">
                      <span class="badge text-bg-dark">BOOKED</span>
                    </c:when>
                    <c:otherwise>
                      <span class="badge text-bg-secondary">CANCELLED</span>
                    </c:otherwise>
                  </c:choose>
                </div>
              </div>
            </div>

          </div>
        </div>
      </div>
    </c:forEach>

    <c:if test="${empty tickets}">
      <div class="col-12">
        <div class="alert alert-secondary">No tickets found for this booking.</div>
      </div>
    </c:if>
  </div>
</div>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
</body>
</html>