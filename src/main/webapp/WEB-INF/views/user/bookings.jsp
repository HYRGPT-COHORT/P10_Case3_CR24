<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="My Bookings" />
<c:set var="activePage" value="bookings" />

<!doctype html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>
<body class="bg-light">

<%@ include file="/WEB-INF/views/fragments/navbar.jspf" %>

<div class="container py-4">
  <h3 class="mb-3">My Bookings</h3>

  <div class="card shadow-sm">
    <div class="table-responsive">
      <table class="table table-striped mb-0 align-middle">
        <thead class="table-light">
        <tr>
          <th>Booking ID</th>
          <th>Flight Number</th>
          <th>Journey Date</th>
          <th>Status</th>
          <th>Action</th>
          <th>Cancel</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="b" items="${bookings}">
          <tr>
            <td><c:out value="${b.bookingId}" /></td>
            <td><c:out value="${b.flightNumber}" /></td>
            <td><c:out value="${b.journeyDate}" /></td>

            <td>
              <c:choose>
                <c:when test="${b.status == 'CONFIRMED'}">
                  <span class="badge text-bg-success">BOOKED</span>
                </c:when>
                <c:otherwise>
                  <span class="badge text-bg-secondary">CANCELLED</span>
                </c:otherwise>
              </c:choose>
            </td>

            <td>
              <a class="btn btn-sm btn-info"
                 href="${pageContext.request.contextPath}/user/bookings/${b.bookingId}/tickets">
                View Tickets
              </a>
            </td>

            <td>
              <c:choose>
                <c:when test="${b.status == 'CONFIRMED' && b.journeyDate >= currentDate}">
                  <form method="post"
                        action="${pageContext.request.contextPath}/user/bookings/${b.bookingId}/cancel"
                        style="margin:0;">
                    <button class="btn btn-sm btn-danger" type="submit">Cancel</button>
                  </form>
                </c:when>
                <c:otherwise>
                  <button class="btn btn-sm btn-outline-secondary" disabled>Cancel</button>
                </c:otherwise>
              </c:choose>
            </td>
          </tr>
        </c:forEach>

        <c:if test="${empty bookings}">
          <tr><td colspan="6" class="text-center text-muted py-4">No bookings found.</td></tr>
        </c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
</body>
</html>
