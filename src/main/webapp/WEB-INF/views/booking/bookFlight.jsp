<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:set var="pageTitle" value="Book Flight" />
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

  <div class="page-wrap">
    <div class="container">
      <div class="card card-shell">
        <div class="card-header">
          <h2 class="mb-0 fw-semibold">Book Flight</h2>
        </div>

        <div class="card-body">
          <div class="alert alert-info mb-4" style="background:#cfefff;border-color:#b6e6ff;">
            <span class="fw-semibold">Flight Number:</span>
            <c:out value="${flight.flightNumber}"/>
          </div>

          <form:form modelAttribute="bookingForm"
                     method="post"
                     action="${pageContext.request.contextPath}/booking/${flight.flightId}/form">

            <div class="field-error mb-2">
              <form:errors element="div"/>
            </div>

            <div class="mb-3">
              <label class="form-label fw-semibold">Journey Date *</label>
              <form:input path="journeyDate" type="date" cssClass="form-control" min="${minJourneyDate}"/>
              <div class="field-error"><form:errors path="journeyDate"/></div>
            </div>

            <div class="mb-4">
              <label class="form-label fw-semibold">Number of Passengers *</label>
              <form:input path="passengerCount" type="number" cssClass="form-control" min="1" max="10"/>
              <div class="field-error"><form:errors path="passengerCount"/></div>
              <div class="help-text">Maximum 10 passengers allowed</div>
            </div>

            <button type="submit" class="btn btn-primary w-100 btn-primary-wide mb-3">
              Book Now
            </button>

            <a class="btn btn-secondary w-100 btn-secondary-wide"
               href="${pageContext.request.contextPath}/">
              Back to Dashboard
            </a>
          </form:form>
        </div>
      </div>
    </div>
  </div>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>