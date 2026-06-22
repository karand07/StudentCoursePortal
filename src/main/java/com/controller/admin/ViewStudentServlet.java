package com.controller.admin;

import java.io.IOException;
import java.util.List;

import com.dao.StudentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.model.Student;

@WebServlet("/admin/viewStudents")
public class ViewStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        StudentDAO dao = new StudentDAO();

        List<Student> studentList = dao.getAllStudents();

        request.setAttribute("studentList", studentList);

        request.getRequestDispatcher("/admin/viewStudents.jsp")
               .forward(request, response);
    }
}