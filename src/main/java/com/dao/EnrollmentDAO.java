package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Course;
import com.model.Enrollment;
import com.util.DBConnection;

public class EnrollmentDAO {

    public boolean enroll(Enrollment enrollment) {

        boolean status = false;

        String sql = "INSERT INTO enrollments(student_id, course_id) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, enrollment.getStudentId());
            ps.setInt(2, enrollment.getCourseId());

            status = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }
    public List<Course> getMyCourses(int studentId) {

        List<Course> courseList = new ArrayList<>();

        String sql = "SELECT c.* FROM courses c " +
                     "INNER JOIN enrollments e " +
                     "ON c.course_id = e.course_id " +
                     "WHERE e.student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Course course = new Course();

                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setFaculty(rs.getString("faculty"));
                course.setCredits(rs.getInt("credits"));

                courseList.add(course);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courseList;
    }
    public boolean dropCourse(int studentId, int courseId) {

        boolean status = false;

        String sql = "DELETE FROM enrollments WHERE student_id = ? AND course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            status = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }
}