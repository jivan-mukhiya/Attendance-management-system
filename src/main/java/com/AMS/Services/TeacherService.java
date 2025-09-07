package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Department;
import com.AMS.Model.Teacher;

public interface TeacherService {

	void addTeacher(Teacher teacher);

	void deleteTeacher(int tid);

	void updateTeacher(Teacher teacher);

	Teacher getTeacherById(int tid);

	List<Teacher> getAllTeacher();

	List<Teacher> findByDepartment(Department department);
}
