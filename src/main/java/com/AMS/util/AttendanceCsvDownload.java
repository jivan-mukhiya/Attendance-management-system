package com.AMS.util;

import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import org.springframework.web.servlet.view.AbstractView;

import com.AMS.Model.Attendance;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AttendanceCsvDownload extends AbstractView {
	@Override
	protected void renderMergedOutputModel(Map<String, Object> model, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition", "attachment;filename=AttendanceList.csv");
		response.setContentType("text/csv");

		@SuppressWarnings("unchecked")
		List<Attendance> list = (List<Attendance>) model.get("aList");

		PrintWriter writer = response.getWriter();
		writer.println("SID,DATE,,FULLNAME,COURSE_TITLE,FACULTY,SEMESTER,STATUS");

		for (Attendance Attendance : list) {
			writer.println(Attendance.getSid() + "," + Attendance.getDate() + "," + Attendance.getName() + ","
					+ Attendance.getCourseTitle() + "," + Attendance.getFaculty() + "," + Attendance.getSemester() + ","
					+ Attendance.getStaus());
		}
	}

}
