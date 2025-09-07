package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Semester;

public interface SemesterService {

	void addSemester(Semester semester);

	void deleteSemester(short Sem_id);

	void updateSemester(Semester semester);

	Semester getSemesterById(short Sem_id);

	List<Semester> getAllSemester();
}
