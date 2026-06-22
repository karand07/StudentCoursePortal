<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Courses</title>
</head>
<body>

<h2>Available Courses</h2>

<table border="1" cellpadding="10">

<tr>

<th>ID</th>
<th>Course</th>
<th>Faculty</th>
<th>Credits</th>
<th>Action</th>

</tr>

<c:forEach var="course" items="${courseList}">

<tr>

<td>${course.courseId}</td>
<td>${course.courseName}</td>
<td>${course.faculty}</td>
<td>${course.credits}</td>

<td>

<a href="${pageContext.request.contextPath}/student/enroll?id=${course.courseId}">
Enroll
</a>

</td>

</tr>

</c:forEach>

</table>

<br>

<a href="dashboard.jsp">Back</a>

</body>
</html>