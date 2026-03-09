<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle"           value="400 - Bad Request" />
<c:set var="pageCss"             value="/resources/css/error.css" />
<c:set var="errorCode"           value="400" />
<c:set var="errorTitle"          value="Bad Request" />
<c:set var="errorDefaultMessage" value="Your request could not be processed." />
<c:set var="errorIcon"           value="fa-circle-exclamation error-icon-yellow" />
<c:set var="extraCssLinks"       value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<c:set var="errorButtons">
  [{"href":"${pageContext.request.contextPath}/","label":"Go Home","icon":"fa-house","cssClass":"btn-primary btn-wide"}]
</c:set>

<%-- Use a request-scoped list instead of JSON — cleaner in JSP --%>
<%
  java.util.List<java.util.Map<String,String>> btns = new java.util.ArrayList<>();
  java.util.Map<String,String> b1 = new java.util.LinkedHashMap<>();
  b1.put("href", request.getContextPath() + "/");
  b1.put("label", "Go Home");
  b1.put("icon", "fa-house");
  b1.put("cssClass", "btn btn-primary btn-wide");
  btns.add(b1);
  request.setAttribute("errorButtons", btns);
%>

<%@ include file="/WEB-INF/views/fragments/error-page.jspf" %>