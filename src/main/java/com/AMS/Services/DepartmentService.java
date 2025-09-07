package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Department;

public interface DepartmentService {
	void addDepartment(Department department);

	void deleteDepartment(short dpt_id);

	void updateDepartment(Department department);

	Department getDepartmentByid(short dpt_id);

	List<Department> getAllDepartment();
}
