<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Booking Confirmed" />
<c:set var="pageCss" value="/resources/css/booking.css" />
<c:set var="activePublicPage" value="home" />
<c:set var="extraCssLinks" value='<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">' />

<!doctype html>
<html lang="en">
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>

<body>
  <%@ include file="/WEB-INF/views/fragments/public-navbar.jspf" %>

  <div class="page-wrap confirm">
    <div class="container">
      <div class="confirm-card">
        <div class="confirm-head">
          <i class="bi bi-check-circle-fill"></i>
          Booking Confirmed!
        </div>

        <div class="p-4 p-md-5 text-center">
          <div class="plane"><i class="bi bi-airplane-fill"></i></div>

          <div class="headline">Congratulations! Your flight is booked!</div>

          <div class="mt-3">
            <div class="booking-pill">
              <i class="bi bi-ticket-perforated"></i>
              Booking ID: <c:out value="${bookingId}" default="—"/>
            </div>
          </div>

          <div class="row tri mt-4 g-4 justify-content-center">
            <div class="col-12 col-md-3 text-center">
              <div class="icon text-success"><i class="bi bi-shield-check"></i></div>
              <div class="title">Secured</div>
              <div class="desc">Your booking is protected</div>
            </div>
            <div class="col-12 col-md-3 text-center">
              <div class="icon text-primary"><i class="bi bi-envelope"></i></div>
              <div class="title">Email Sent</div>
              <div class="desc">Confirmation details sent</div>
            </div>
            <div class="col-12 col-md-3 text-center">
              <div class="icon text-info"><i class="bi bi-calendar2-check"></i></div>
              <div class="title">Ready</div>
              <div class="desc">Check-in 24hrs before</div>
            </div>
          </div>

          <div class="next-steps mt-4 text-start">
            <div class="hdr"><i class="bi bi-info-circle"></i> Next Steps:</div>
            <ul>
              <li><i class="bi bi-check2"></i><span>Save your booking ID for future reference</span></li>
              <li><i class="bi bi-check2"></i><span>Check your email for detailed itinerary</span></li>
              <li><i class="bi bi-check2"></i><span>Arrive at airport 2 hours before departure</span></li>
              <li><i class="bi bi-check2"></i><span>Complete online check-in 24 hours before flight</span></li>
            </ul>
          </div>

          <div class="row mt-4 g-3 justify-content-center">
            <div class="col-12 col-md-5">
              <a class="btn btn-success w-100 btn-lg-wide" href="${pageContext.request.contextPath}/">
                <i class="bi bi-house-door-fill me-2"></i>Go to Dashboard
              </a>
            </div>
            <div class="col-12 col-md-5">
              <button type="button" class="btn btn-outline-primary w-100 btn-lg-wide" onclick="window.print()">
                <i class="bi bi-printer me-2"></i>Print Confirmation
              </button>
            </div>
          </div>

        </div>
      </div>
    </div>
  </div>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>