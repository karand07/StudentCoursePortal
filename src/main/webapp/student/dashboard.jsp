<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
</head>
<body>

<h2>Welcome ${student.name}</h2>

<hr>

<a href="${pageContext.request.contextPath}/student/viewCourses">
    View Available Courses
</a>

<br><br>

<a href="${pageContext.request.contextPath}/student/myCourses">
    My Courses
</a>

<br><br>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>
</body>
</html>