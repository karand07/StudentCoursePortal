package com.controller.admin;

import java.io.IOException;

import com.dao.CourseDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Course;

@WebServlet("/admin/addCourse")
public class AddCourseServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String courseName = request.getParameter("courseName");
		String faculty = request.getParameter("faculty");
		int credits = Integer.parseInt(request.getParameter("credits"));

		Course course = new Course(courseName, faculty, credits);

		CourseDAO dao = new CourseDAO();

		if (dao.addCourse(course)) {
			response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
		} else {
			response.sendRedirect(request.getContextPath() + "/admin/addCourse.jsp");
		}
	}
}