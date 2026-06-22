package com.controller.student;

import java.io.IOException;
import java.util.List;

import com.dao.EnrollmentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Course;
import com.model.Student;

@WebServlet("/student/myCourses")
public class MyCoursesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Student student = (Student) session.getAttribute("student");

        EnrollmentDAO dao = new EnrollmentDAO();

        List<Course> courseList = dao.getMyCourses(student.getStudentId());

        request.setAttribute("courseList", courseList);

        request.getRequestDispatcher("/student/myCourses.jsp")
               .forward(request, response);
    }
}