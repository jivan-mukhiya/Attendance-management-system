package com.AMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;

import com.AMS.Model.Attendance;

@Controller
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
	List<Attendance> findByDateAndCourseTitle(String date, String courseTitle);

	int countBySidAndStausAndCourseTitle(String sid, String status, String course);

	List<Attendance> findByFacultyAndSemesterAndCourseTitleAndDate(String faculty, String semester, String courseName,
			String date);

	Attendance findBySidAndDateAndFacultyAndSemesterAndCourseTitle(String sid, String date, String faculty,
			String semester, String course);
}
