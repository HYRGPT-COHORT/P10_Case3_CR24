<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:set var="pageTitle" value="Flight Reservation - Home" />
<c:set var="pageCss" value="/resources/css/home.css" />
<c:set var="activeHomePage" value="home" />
<c:set var="extraCssLinks" value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<!DOCTYPE html>
<html>
<head>
  <%@ include file="/WEB-INF/views/fragments/head.jspf" %>
</head>

<body>
  <%@ include file="/WEB-INF/views/fragments/home-navbar.jspf" %>

  <main class="container my-4">
    <div class="row g-4">
      <div class="col-lg-6">
        <div class="card card-soft" id="search">
          <div class="card-header bg-white border-0 pt-3">
            <h5 class="fw-bold mb-0">
              <i class="fa-solid fa-magnifying-glass me-2 text-secondary"></i>Search Flights
            </h5>
          </div>

          <div class="card-body">
            <form:form modelAttribute="flightSearchForm"
                       method="post"
                       action="${pageContext.request.contextPath}/flights/search">

              <div class="mb-3">
                <label class="form-label">From</label>
                <form:input path="from" cssClass="form-control" placeholder="Enter departure city"/>
                <div class="error"><form:errors path="from"/></div>
              </div>

              <div class="mb-3">
                <label class="form-label">To</label>
                <form:input path="to" cssClass="form-control" placeholder="Enter destination city"/>
                <div class="error"><form:errors path="to"/></div>
              </div>

              <button type="submit" class="btn btn-primary btn-wide w-100">
                <i class="fa-solid fa-magnifying-glass me-2"></i>Search Flights
              </button>
            </form:form>
          </div>
        </div>
      </div>

      <c:if test="${empty sessionScope.AUTH_USER}">
        <div class="col-lg-6">
          <div class="card card-soft">
            <div class="card-header bg-white border-0 pt-3">
              <h5 class="fw-bold mb-0">
                <i class="fa-regular fa-user me-2 text-secondary"></i>User Actions
              </h5>
            </div>

            <div class="card-body">
              <p class="text-secondary mb-3">Please login to book flights and access your account.</p>

              <div class="d-grid gap-2">
                <a class="btn btn-primary btn-wide" href="${pageContext.request.contextPath}/login">
                  <i class="fa-solid fa-right-to-bracket me-2"></i>Login
                </a>
                <a class="btn btn-outline-secondary btn-wide" href="${pageContext.request.contextPath}/signup">
                  <i class="fa-solid fa-user-plus me-2"></i>Sign Up
                </a>
              </div>
            </div>
          </div>
        </div>
      </c:if>
    </div>

    <c:if test="${not empty flights}">
      <div class="card card-soft mt-4">
        <div class="card-header bg-white border-0 pt-3 d-flex align-items-center justify-content-between">
          <h5 class="fw-bold mb-0">
            <i class="fa-solid fa-plane me-2 text-secondary"></i>Available Flights
          </h5>
          <span class="text-secondary small">
            <i class="fa-regular fa-circle-check me-1"></i>
            <c:out value="${flights.size()}"/> found
          </span>
        </div>

        <div class="card-body pt-2">
          <div class="table-responsive">
            <table class="table align-middle mb-0">
              <thead>
                <tr>
                  <th style="min-width:140px;">Flight</th>
                  <th style="min-width:220px;">Route</th>
                  <th style="min-width:220px;">Schedule</th>
                  <th style="min-width:120px;">Price</th>
                  <th style="min-width:160px;">Action</th>
                </tr>
              </thead>
              <tbody>
                <c:forEach var="f" items="${flights}">
                  <tr>
                    <td><span class="pill-flight"><c:out value="${f.flightNumber}"/></span></td>
                    <td><c:out value="${f.source}"/> &rarr; <c:out value="${f.destination}"/></td>
                    <td class="text-secondary">
                      Dep: <c:out value="${f.departureTime}"/>  |
                      Arr: <c:out value="${f.arrivalTime}"/>
                    </td>
                    <td class="fw-semibold"><c:out value="${f.pricePerSeat}"/></td>
                    <td>
                      <c:choose>
                        <c:when test="${empty sessionScope.AUTH_USER}">
                          <a class="btn btn-outline-primary btn-sm" href="${pageContext.request.contextPath}/login">
                            <i class="fa-solid fa-right-to-bracket me-1"></i>Login to Book
                          </a>
                        </c:when>
                        <c:otherwise>
                          <a class="btn btn-success btn-sm" href="${pageContext.request.contextPath}/booking/${f.flightId}/form">
                            <i class="fa-solid fa-ticket me-1"></i>Book
                          </a>
                        </c:otherwise>
                      </c:choose>
                    </td>
                  </tr>
                </c:forEach>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </c:if>
  </main>

  <%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
  <%@ include file="/WEB-INF/views/fragments/scripts.jspf" %>
</body>
</html>