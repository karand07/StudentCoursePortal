package com.controller.admin;

import java.io.IOException;

import com.dao.CourseDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Course;

@WebServlet("/admin/editCourse")
public class EditCourseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        CourseDAO dao = new CourseDAO();

        Course course = dao.getCourseById(id);

        request.setAttribute("course", course);

        request.getRequestDispatcher("/admin/editCourse.jsp")
               .forward(request, response);
    }
}