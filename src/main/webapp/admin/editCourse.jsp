<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Course</title>
</head>
<body>

<h2>Edit Course</h2>

<form action="${pageContext.request.contextPath}/admin/updateCourse" method="post">

    <input type="hidden" name="courseId" value="${course.courseId}">

    <label>Course Name</label><br>
    <input type="text" name="courseName" value="${course.courseName}"><br><br>

    <label>Faculty</label><br>
    <input type="text" name="faculty" value="${course.faculty}"><br><br>

    <label>Credits</label><br>
    <input type="number" name="credits" value="${course.credits}"><br><br>


    <input type="submit" value="Update Course">

</form>

</body>
</html>