<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Courses</title>
</head>
<body>

<h2>All Courses</h2>

<table border="1" cellpadding="10">

<tr>
    <th>ID</th>
    <th>Course Name</th>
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

        <a href="editCourse?id=${course.courseId}">Edit</a>

        |

        <a href="deleteCourse?id=${course.courseId}">Delete</a>

    </td>

</tr>

</c:forEach>

</table>

<br>

<a href="dashboard.jsp">Back</a>

</body>
</html>