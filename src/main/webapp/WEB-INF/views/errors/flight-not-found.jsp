<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle"           value="Flight Not Found" />
<c:set var="pageCss"             value="/resources/css/error.css" />
<c:set var="errorTitle"          value="Flight Not Found" />
<c:set var="errorDefaultMessage" value="The requested flight does not exist." />
<c:set var="errorIcon"           value="fa-plane-slash error-icon-gray" />
<c:set var="extraCssLinks"       value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<%
  java.util.List<java.util.Map<String,String>> btns = new java.util.ArrayList<>();
  java.util.Map<String,String> b1 = new java.util.LinkedHashMap<>();
  b1.put("href", request.getContextPath() + "/flights/search");
  b1.put("label", "Back to Search");
  b1.put("icon", "fa-magnifying-glass");
  b1.put("cssClass", "btn btn-primary btn-wide");
  btns.add(b1);
  java.util.Map<String,String> b2 = new java.util.LinkedHashMap<>();
  b2.put("href", request.getContextPath() + "/");
  b2.put("label", "Go Home");
  b2.put("icon", "fa-house");
  b2.put("cssClass", "btn btn-outline-secondary btn-wide");
  btns.add(b2);
  request.setAttribute("errorButtons", btns);
%>

<%@ include file="/WEB-INF/views/fragments/error-page.jspf" %>