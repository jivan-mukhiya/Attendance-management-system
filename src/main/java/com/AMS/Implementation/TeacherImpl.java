package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Department;
import com.AMS.Model.Teacher;
import com.AMS.Repository.TeacherRepository;
import com.AMS.Services.TeacherService;

@Service
public class TeacherImpl implements TeacherService {
	@Autowired
	private TeacherRepository teacherRepository;

	@Override
	public void addTeacher(Teacher teacher) {
		teacherRepository.save(teacher);

	}

	@Override
	public void deleteTeacher(int tid) {
		teacherRepository.deleteById(tid);

	}

	@Override
	public void updateTeacher(Teacher teacher) {
		teacherRepository.save(teacher);

	}

	@Override
	public Teacher getTeacherById(int tid) {

		return teacherRepository.findById(tid).get();
	}

	@Override
	public List<Teacher> getAllTeacher() {

		return teacherRepository.findAll();
	}

	@Override
	public List<Teacher> findByDepartment(Department department) {

		List<Teacher> list = teacherRepository.findByDepartment(department);
		return list;
	}

}
