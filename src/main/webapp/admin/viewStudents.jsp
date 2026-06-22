<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Students</title>
</head>
<body>

<h2>Registered Students</h2>

<table border="1" cellpadding="10">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
</tr>

<c:forEach var="student" items="${studentList}">
<tr>

    <td>${student.studentId}</td>
    <td>${student.name}</td>
    <td>${student.email}</td>

</tr>
</c:forEach>

</table>

<br>

<a href="dashboard.jsp">Back</a>

</body>
</html>