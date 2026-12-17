<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Registration Successful</h1>
    <p class="success"><c:out value="${student.name}"/> (Roll No <c:out value="${student.rollNo}"/>) has been registered.</p>

    <h2>All Registered Students</h2>
    <table>
        <tr><th>Roll No</th><th>Name</th><th>Gender</th><th>Course</th><th>Sem</th><th>Email</th><th>City</th></tr>
        <c:forEach var="s" items="${students}">
            <tr>
                <td><c:out value="${s.rollNo}"/></td>
                <td><c:out value="${s.name}"/></td>
                <td><c:out value="${s.gender}"/></td>
                <td><c:out value="${s.course}"/></td>
                <td><c:out value="${s.semester}"/></td>
                <td><c:out value="${s.email}"/></td>
                <td><c:out value="${s.city}"/></td>
            </tr>
        </c:forEach>
    </table>
    <a class="button" href="${pageContext.request.contextPath}/index.jsp">Register another student</a>
</div>
</body>
</html>
