package com.controller.student;

import java.io.IOException;
import java.util.List;

import com.dao.CourseDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Course;

@WebServlet("/student/viewCourses")
public class ViewAvailableCoursesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        CourseDAO dao = new CourseDAO();

        List<Course> courseList = dao.getAllCourses();

        request.setAttribute("courseList", courseList);

        request.getRequestDispatcher("/student/viewCourses.jsp")
               .forward(request, response);
    }
}