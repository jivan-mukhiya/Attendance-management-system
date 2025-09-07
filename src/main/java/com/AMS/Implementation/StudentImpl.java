 package com.AMS.Implementation;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Attendance;
import com.AMS.Model.Course;
import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;
import com.AMS.Model.Student;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Repository.StudentRepository;
import com.AMS.Services.StudentService;
import com.AMS.util.Date;

@Service
public class StudentImpl implements StudentService {
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private AttendanceRepository attendanceRepository;

	@Override
	public void addStudent(Student student) {
		studentRepository.save(student);
		

	}

	@Override
	public void deleteStudent(long sid) {
		studentRepository.deleteById(sid);

	}

	@Override
	public void updateStudent(Student student) {
		studentRepository.save(student);

	}

	@Override
	public Student getStudentById(long sid) {

		return studentRepository.findById(sid).get();
	}

	@Override
	public List<Student> getAllStudent() {

		return studentRepository.findAll();
	}

	@Override
	public List<Student> getFilteredData(Faculty faculty, Semester semester, Course course) {
		String todayDate = Date.getDate();
		List<Student> dataList = studentRepository.findByFacultyAndSemester(faculty, semester);
		Iterator<Student> studentIterator = dataList.iterator();
		while (studentIterator.hasNext()) {
			Student s = studentIterator.next();
			Attendance a = attendanceRepository.findBySidAndDateAndFacultyAndSemesterAndCourseTitle(
					String.valueOf(s.getSid()), todayDate, faculty.getFname(), semester.getSemester(),
					course.getCourseName());
			if (Objects.nonNull(a)) {
				studentIterator.remove();
			}
		}
		return dataList;
	}

	@Override
	public Student getByUsernameAndPassword(String username, String password) {
		Student student = studentRepository.findByUserUsernameAndUserPassword(username, password);
		return student;
	}

	@Override
	public List<Student> getStudentFilter(Faculty faculty, Semester semester) {
		List<Student> StudentList = studentRepository.findByFacultyAndSemester(faculty, semester);

		return StudentList;
	}

}
