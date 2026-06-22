package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Course;
import com.util.DBConnection;

public class CourseDAO {

	public boolean addCourse(Course course) {

		boolean status = false;

		String sql = "INSERT INTO courses(course_name, faculty, credits, capacity) VALUES(?,?,?)";

		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, course.getCourseName());
			ps.setString(2, course.getFaculty());
			ps.setInt(3, course.getCredits());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return status;
	}
	public List<Course> getAllCourses() {

	    List<Course> courseList = new ArrayList<>();

	    String sql = "SELECT * FROM courses";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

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
	public Course getCourseById(int courseId) {

	    Course course = null;

	    String sql = "SELECT * FROM courses WHERE course_id = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, courseId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            course = new Course();

	            course.setCourseId(rs.getInt("course_id"));
	            course.setCourseName(rs.getString("course_name"));
	            course.setFaculty(rs.getString("faculty"));
	            course.setCredits(rs.getInt("credits"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return course;
	}
	public boolean updateCourse(Course course) {

	    boolean status = false;

	    String sql = "UPDATE courses SET course_name=?, faculty=?, credits=? WHERE course_id=?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, course.getCourseName());
	        ps.setString(2, course.getFaculty());
	        ps.setInt(3, course.getCredits());
	        ps.setInt(4, course.getCourseId());

	        status = ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean deleteCourse(int courseId) {

	    boolean status = false;

	    String sql = "DELETE FROM courses WHERE course_id = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, courseId);

	        status = ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return status;
	}
}