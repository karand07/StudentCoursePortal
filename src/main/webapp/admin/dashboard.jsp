<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>
<body>

<h2>Welcome ${admin.name}</h2>

<hr>

<a href="../admin/addCourse.jsp">Add Course</a>

<br><br>

<a href="../admin/viewCourses">View Courses</a>

<br><br>

<a href="../admin/viewStudents">View Students</a>

<br><br>

<a href="../logout">Logout</a>

</body>
</html>