package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Semester;
import com.AMS.Repository.SemesterRepository;
import com.AMS.Services.SemesterService;

@Service
public class SemesterImpl implements SemesterService {
	@Autowired
	private SemesterRepository semesterRepository;

	@Override
	public void addSemester(Semester semester) {
		semesterRepository.save(semester);

	}

	@Override
	public void deleteSemester(short Sem_id) {
		semesterRepository.deleteById(Sem_id);

	}

	@Override
	public void updateSemester(Semester semester) {
		semesterRepository.save(semester);

	}

	@Override
	public Semester getSemesterById(short Sem_id) {

		return semesterRepository.findById(Sem_id).get();
	}

	@Override
	public List<Semester> getAllSemester() {

		return semesterRepository.findAll();
	}

}
