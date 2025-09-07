package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Faculty;

public interface FacultyService {

	void addFaculty(Faculty faculty);

	void deleteFaculty(short fid);

	void updateFaculty(Faculty faculty);

	Faculty getFacultyById(short fid);

	List<Faculty> getAllFaculty();
}
