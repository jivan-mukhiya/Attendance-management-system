package com.AMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AMS.Model.Course;
import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {
	List<Course> findByTeacherTid(Long tid);

	Course findByCourseName(String courseName);
	List<Course> findBySemesterAndFaculty(Semester semester,Faculty faculty);

}
