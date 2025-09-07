package com.AMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;
import com.AMS.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	List<Student> findByFacultyAndSemester(Faculty faculty, Semester semester);

	Student findByUserUsernameAndUserPassword(String username, String password);
	 Student findBySid(Long sid);

}
