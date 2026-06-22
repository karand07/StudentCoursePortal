<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>
</head>
<body>

    <h2>Student Registration</h2>
    <%
         String error = (String) request.getAttribute("error");
         if(error != null){
     %>

    <p style="color:red;"><%= error %></p>

     <%
       }
      %>
    <form action="register" method="post">

        <label>Name</label><br>
        <input type="text" name="name"><br><br>

        <label>Email</label><br>
        <input type="email" name="email"><br><br>

        <label>Password</label><br>
        <input type="password" name="password"><br><br>

        <label>Confirm Password</label><br>
        <input type="password" name="confirmPassword"><br><br>

        <input type="submit" value="Register">

    </form>

</body>
</html>