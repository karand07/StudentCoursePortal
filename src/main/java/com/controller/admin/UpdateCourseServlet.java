package com.controller.admin;

import java.io.IOException;

import com.dao.CourseDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Course;

@WebServlet("/admin/updateCourse")
public class UpdateCourseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Course course = new Course();

        course.setCourseId(Integer.parseInt(request.getParameter("courseId")));
        course.setCourseName(request.getParameter("courseName"));
        course.setFaculty(request.getParameter("faculty"));
        course.setCredits(Integer.parseInt(request.getParameter("credits")));

        CourseDAO dao = new CourseDAO();

        dao.updateCourse(course);

        response.sendRedirect(request.getContextPath() + "/admin/viewCourses");
    }
}