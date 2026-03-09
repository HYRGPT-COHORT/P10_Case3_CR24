<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:set var="pageTitle" value="Add Passenger" />
<c:set var="pageCss" value="/resources/css/booking.css" />
<c:set var="activePublicPage" value="home" />
<c:set var="extraCssLinks" value='<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">' />

<c:set var="remainingPassengers" value="${total - index + 1}" />
<c:set var="progressPct" value="${(index * 100) / total}" />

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
          <h2 class="mb-0 fw-semibold">Add Passenger <c:out value="${index}"/></h2>
          <div class="subtle">Remaining passengers: <c:out value="${remainingPassengers}"/></div>
        </div>

        <div class="card-body">
          <form:form modelAttribute="passengerForm"
                     method="post"
                     action="${pageContext.request.contextPath}/booking/passenger/${index}">

            <div class="field-error mb-2">
              <form:errors element="div"/>
            </div>

            <div class="mb-3">
              <label class="form-label fw-semibold">Passenger Name *</label>
              <form:input path="name" cssClass="form-control" placeholder="Enter full name"/>
              <div class="field-error"><form:errors path="name"/></div>
            </div>

            <div class="mb-3">
              <label class="form-label fw-semibold">Age *</label>
              <form:input path="age" type="number" min="0" max="120" cssClass="form-control"/>
              <div class="field-error"><form:errors path="age"/></div>
            </div>

            <div class="mb-4">
              <label class="form-label fw-semibold">Gender *</label>
              <form:select path="gender" cssClass="form-select">
                <form:option value="" label="Select Gender"/>
                <form:option value="Male" label="Male"/>
                <form:option value="Female" label="Female"/>
                <form:option value="Other" label="Other"/>
              </form:select>
              <div class="field-error"><form:errors path="gender"/></div>
            </div>

            <button type="submit" class="btn btn-primary w-100 btn-primary-wide">
              <c:choose>
                <c:when test="${index == total}">Complete Booking</c:when>
                <c:otherwise>Add Passenger &amp; Continue</c:otherwise>
              </c:choose>
            </button>

            <div class="progress-wrap">
              <div class="progress" role="progressbar"
                   aria-label="Passenger progress"
                   aria-valuenow="${progressPct}" aria-valuemin="0" aria-valuemax="100">
                <div class="progress-bar" style="width: ${progressPct}%"></div>
              </div>
              <div class="progress-label">
                Passenger <c:out value="${index}"/> of <c:out value="${total}"/>
              </div>
            </div>

          </form:form>
        </div>
      </div>
    </div>
  </div>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>