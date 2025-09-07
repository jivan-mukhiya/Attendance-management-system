package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Course;
import com.AMS.Repository.CourseRepository;
import com.AMS.Services.CourseService;

@Service
public class CourseImpl implements CourseService {

	@Autowired
	private CourseRepository courseRepository;

	@Override
	public void assignCourse(Course course) {
		courseRepository.save(course);

	}

	@Override
	public List<Course> getCourseNamesByTeacherId(Long tid) {
		List<Course> courses = courseRepository.findByTeacherTid(tid);

		return courses;
	}

	@Override
	public List<Course> findAllCourse() {

		return courseRepository.findAll();
	}

	@Override
	public void deleteCourse(String Cid) {
		courseRepository.deleteById(Cid);

	}

	@Override
	public void updateCourse(Course course) {
		courseRepository.save(course);
	}

	@Override
	public Course getByCid(String Cid) {

		return courseRepository.findById(Cid).get();
	}

}
