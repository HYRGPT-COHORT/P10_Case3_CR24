<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Add Flight" />
<c:set var="activeAdminPage" value="addFlight" />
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
    <div class="row justify-content-center">
      <div class="col-lg-8 col-xl-7">
        <div class="card card-soft">
          <div class="card-header bg-white border-0 pt-3">
            <h5 class="fw-bold mb-0">
              <i class="fa-solid fa-plane-circle-plus me-2 text-secondary"></i>Add Flight
            </h5>
          </div>

          <div class="card-body">
            <form:form modelAttribute="addFlightForm" method="post"
                       action="${pageContext.request.contextPath}/admin/flights/new">

              <div class="row g-3">
                <div class="col-md-6">
                  <label class="form-label">Flight Number</label>
                  <form:input path="flightNumber" cssClass="form-control" placeholder="Enter flight number"/>
                  <div class="error"><form:errors path="flightNumber"/></div>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Capacity</label>
                  <form:input path="capacity" cssClass="form-control" type="number" placeholder="0"/>
                  <div class="error"><form:errors path="capacity"/></div>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Source</label>
                  <form:input path="source" cssClass="form-control" placeholder="Enter source city"/>
                  <div class="error"><form:errors path="source"/></div>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Destination</label>
                  <form:input path="destination" cssClass="form-control" placeholder="Enter destination city"/>
                  <div class="error"><form:errors path="destination"/></div>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Departure Time</label>
                  <div class="input-icon">
                    <form:input path="departureTime" cssClass="form-control" type="time"/>
                    <i class="fa-regular fa-clock"></i>
                  </div>
                  <div class="error"><form:errors path="departureTime"/></div>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Arrival Time</label>
                  <div class="input-icon">
                    <form:input path="arrivalTime" cssClass="form-control" type="time"/>
                    <i class="fa-regular fa-clock"></i>
                  </div>
                  <div class="error"><form:errors path="arrivalTime"/></div>
                </div>

                <div class="col-12">
                  <label class="form-label">Price per Seat</label>
                  <div class="input-icon">
                    <form:input path="pricePerSeat" cssClass="form-control" type="number" step="0.01" placeholder="0.00"/>
                    <i class="fa-solid fa-indian-rupee-sign"></i>
                  </div>
                  <div class="error"><form:errors path="pricePerSeat"/></div>
                </div>

                <div class="col-12 mt-2">
                  <button type="submit" class="btn btn-success w-100 btn-wide">
                    <i class="fa-solid fa-circle-plus me-2"></i>Add Flight
                  </button>
                  <div class="text-center mt-2">
                    <a class="text-decoration-none" href="${pageContext.request.contextPath}/admin/dashboard">
                      Cancel and return to Dashboard
                    </a>
                  </div>
                </div>
              </div>

            </form:form>
          </div>
        </div>
      </div>
    </div>
  </main>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>