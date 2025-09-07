package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Attendance;

public interface AttendanceService {

	void addAttendance(Attendance attendance);

	void updateAttendance(Attendance attendance);

	Attendance getAttendanceListById(long id);

	List<Attendance> findAllAttendance();
}
