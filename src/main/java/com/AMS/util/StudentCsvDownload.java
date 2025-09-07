package com.AMS.util;

import java.io.PrintWriter;

import java.util.List;
import java.util.Map;

import org.springframework.web.servlet.view.AbstractView;

import com.AMS.Model.Student;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class StudentCsvDownload extends AbstractView {

	@Override
	protected void renderMergedOutputModel(Map<String, Object> model, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition", "attachment;filename=student.csv");
		response.setContentType("text/csv");

		@SuppressWarnings("unchecked")
		List<Student> list = (List<Student>) model.get("sList");

		PrintWriter writer = response.getWriter();
		writer.println("SID,FULLNAME,ADDRESS,EMAIL,PHONE,AGE,GENDER,FACULTY,SEMESTER");

		for (Student student : list) {
			writer.println(student.getSid() + "," + student.getFullName() + "," + student.getAddress() + ","
					+ student.getEmail() + "," + student.getPhone() + "," + student.getAge() + "," + student.getGender()
					+ "," + student.getFaculty().getFname() + "," + student.getSemester().getSemester());
		}
	}
}
