<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Course</title>
</head>
<body>

	<h2>Add New Course</h2>

	<form action="../admin/addCourse" method="post">

		<label>Course Name</label><br>
		<input type="text" name="courseName" required><br><br>

		<label>Faculty</label><br>
		<input type="text" name="faculty" required><br><br>

		<label>Credits</label><br>
		<input type="number" name="credits" required><br><br>

		<input type="submit" value="Add Course">

	</form>

	<br>

	<a href="dashboard.jsp">Back</a>

</body>
</html>