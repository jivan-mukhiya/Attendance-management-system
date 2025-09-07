package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Faculty;
import com.AMS.Repository.FacultyRepository;
import com.AMS.Services.FacultyService;

@Service
public class FacultyImpl implements FacultyService {
	@Autowired
	private FacultyRepository facultyRepository;

	@Override
	public void addFaculty(Faculty faculty) {
		facultyRepository.save(faculty);

	}

	@Override
	public void deleteFaculty(short fid) {
		facultyRepository.deleteById(fid);

	}

	@Override
	public void updateFaculty(Faculty faculty) {
		facultyRepository.save(faculty);

	}

	@Override
	public Faculty getFacultyById(short fid) {

		return facultyRepository.findById(fid).get();

	}

	@Override
	public List<Faculty> getAllFaculty() {
		return facultyRepository.findAll();
	}

}
