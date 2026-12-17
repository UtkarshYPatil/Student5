<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Failed</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Registration Failed</h1>
    <p class="error"><c:out value="${error}"/></p>
    <a class="button" href="${pageContext.request.contextPath}/index.jsp">Go back to the form</a>
</div>
</body>
</html>
