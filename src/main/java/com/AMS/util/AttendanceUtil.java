package com.AMS.util;

import com.AMS.Repository.AttendanceRepository;

public class AttendanceUtil {
	private final AttendanceRepository attendanceRepository;

	public AttendanceUtil(AttendanceRepository attendanceRepository) {
		this.attendanceRepository = attendanceRepository;
	}

	private int present;
	private int absent;

	public void present(String sid,String Course) {
		present = attendanceRepository.countBySidAndStausAndCourseTitle(sid, "Present",Course);
	}

	public void absent(String sid,String Course) {
		absent = attendanceRepository.countBySidAndStausAndCourseTitle(sid, "Absent",Course);
	}

	public int totalPresent() {
		return present;
	}

	public int totalAbsent() {
		return absent;
	}

	public int totalDays() {
		return present + absent;
	}

	public float presentPrecentage() {
        int totalDays = totalDays();
        if (totalDays == 0) {
            return 0; // Return 0 if there are no total days
        } else {
            return (present * 100f) / totalDays;
        }
    }

    public float absentPercentage() {
        int totalDays = totalDays();
        if (totalDays == 0) {
            return 0; // Return 0 if there are no total days
        } else {
            return (absent * 100f) / totalDays;
        }
    }
}
