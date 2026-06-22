package com.controller.student;

import java.io.IOException;

import com.dao.EnrollmentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Enrollment;
import com.model.Student;

@WebServlet("/student/enroll")
public class EnrollServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("id"));

        HttpSession session = request.getSession(false);

        Student student = (Student) session.getAttribute("student");

        Enrollment enrollment = new Enrollment();

        enrollment.setStudentId(student.getStudentId());
        enrollment.setCourseId(courseId);

        EnrollmentDAO dao = new EnrollmentDAO();

        dao.enroll(enrollment);

        response.sendRedirect(request.getContextPath() + "/student/myCourses");
    }
    
}