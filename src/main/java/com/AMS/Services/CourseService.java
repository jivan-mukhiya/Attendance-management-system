package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Course;

public interface CourseService {

	void assignCourse(Course course);

	List<Course> getCourseNamesByTeacherId(Long tid);

	List<Course> findAllCourse();

	void deleteCourse(String Cid);

	void updateCourse(Course course);

	Course getByCid(String Cid);

}
