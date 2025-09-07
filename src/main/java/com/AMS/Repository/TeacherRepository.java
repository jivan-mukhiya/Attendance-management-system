package com.AMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AMS.Model.Department;
import com.AMS.Model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
	Teacher findByUserUsernameAndUserPassword(String username, String password);

	List<Teacher> findByDepartment(Department department);
}
