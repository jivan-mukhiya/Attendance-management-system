package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Course;
import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;
import com.AMS.Model.Student;

public interface StudentService {

	void addStudent(Student student);

	void deleteStudent(long sid);

	void updateStudent(Student student);

	Student getStudentById(long sid);

	List<Student> getAllStudent();

	List<Student> getFilteredData(Faculty faculty, Semester semester, Course course);

	List<Student> getStudentFilter(Faculty faculty, Semester semester);

	Student getByUsernameAndPassword(String username, String password);
}