package com.controller.student;

import java.io.IOException;

import com.dao.EnrollmentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.model.Student;

@WebServlet("/student/dropCourse")
public class DropCourseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("id"));

        HttpSession session = request.getSession(false);

        Student student = (Student) session.getAttribute("student");

        EnrollmentDAO dao = new EnrollmentDAO();

        dao.dropCourse(student.getStudentId(), courseId);

        response.sendRedirect(request.getContextPath() + "/student/myCourses");
    }
}