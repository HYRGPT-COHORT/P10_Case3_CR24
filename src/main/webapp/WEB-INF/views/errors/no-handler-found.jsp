<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle"           value="404 - Not Found" />
<c:set var="pageCss"             value="/resources/css/error.css" />
<c:set var="errorCode"           value="404" />
<c:set var="errorTitle"          value="Page Not Found" />
<c:set var="errorDefaultMessage" value="The page you requested was not found." />
<c:set var="errorIcon"           value="fa-map-location-dot error-icon-blue" />
<c:set var="extraCssLinks"       value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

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