package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Department;
import com.AMS.Repository.DepartmentRepository;
import com.AMS.Services.DepartmentService;

@Service
public class DepartmentImpl implements DepartmentService {
	@Autowired
	private DepartmentRepository departmentRepository;

	@Override
	public void addDepartment(Department department) {
		departmentRepository.save(department);

	}

	@Override
	public void deleteDepartment(short dpt_id) {
		departmentRepository.deleteById(dpt_id);

	}

	@Override
	public void updateDepartment(Department department) {
		departmentRepository.save(department);
	}

	@Override
	public Department getDepartmentByid(short dpt_id) {

		return departmentRepository.findById(dpt_id).get();
	}

	@Override
	public List<Department> getAllDepartment() {

		return departmentRepository.findAll();
	}

}
