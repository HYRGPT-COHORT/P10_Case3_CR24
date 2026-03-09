<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle"           value="Login Failed" />
<c:set var="pageCss"             value="/resources/css/error.css" />
<c:set var="errorTitle"          value="Login Failed" />
<c:set var="errorDefaultMessage" value="Invalid email or password." />
<c:set var="errorIcon"           value="fa-circle-xmark error-icon-red" />
<c:set var="extraCssLinks"       value='<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">' />

<%
  java.util.List<java.util.Map<String,String>> btns = new java.util.ArrayList<>();
  java.util.Map<String,String> b1 = new java.util.LinkedHashMap<>();
  b1.put("href", request.getContextPath() + "/login");
  b1.put("label", "Back to Login");
  b1.put("icon", "fa-right-to-bracket");
  b1.put("cssClass", "btn btn-primary btn-wide");
  btns.add(b1);
  request.setAttribute("errorButtons", btns);
%>

<%@ include file="/WEB-INF/views/fragments/error-page.jspf" %>