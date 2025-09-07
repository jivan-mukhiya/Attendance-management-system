package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Attendance;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Services.AttendanceService;

@Service
public class AttendanceImpl implements AttendanceService {

	@Autowired
	private AttendanceRepository attendanceRepository;

	@Override
	public void addAttendance(Attendance attendance) {
		attendanceRepository.save(attendance);

	}

	@Override
	public void updateAttendance(Attendance attendance) {
		attendanceRepository.save(attendance);

	}

	@Override
	public Attendance getAttendanceListById(long id) {

		return attendanceRepository.findById(id).get();
	}

	@Override
	public List<Attendance> findAllAttendance() {

		return attendanceRepository.findAll();
	}

}
