package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Course;
import com.AMS.Model.Student;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Repository.CourseRepository;
import com.AMS.Services.StudentService;
import com.AMS.util.AttendanceUtil;

import jakarta.servlet.http.HttpSession;

@Controller
public class StudentViewController {
	
	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private StudentService studentService;

	@Autowired
	private AttendanceRepository attendanceRepository;

	@GetMapping("/StudentViewAttendance")
	public String getAttendanceView(HttpSession session, Model model) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		String username = (String) session.getAttribute("username");
		String password = (String) session.getAttribute("password");
		Student student = studentService.getByUsernameAndPassword(username, password);
		List<Course> list=courseRepository.findBySemesterAndFaculty(student.getSemester(), student.getFaculty());
		model.addAttribute("course", list);
		
		return "StudentViewAttendance";
	}

	@GetMapping("/StudentDetails")
	public String getDetails(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		String username = (String) session.getAttribute("username");
		String password = (String) session.getAttribute("password");
		Student student = studentService.getByUsernameAndPassword(username, password);
		model.addAttribute("Student", student);
		return "StudentDetails";
	}
	
	@PostMapping("/courseFilter")
	public String filteCourse(HttpSession session,@RequestParam String course,Model model) {
		String username = (String) session.getAttribute("username");
		String password = (String) session.getAttribute("password");
		Student student = studentService.getByUsernameAndPassword(username, password);
		List<Course> list=courseRepository.findBySemesterAndFaculty(student.getSemester(), student.getFaculty());
		model.addAttribute("course", list);
		Long value = student.getSid();
		String sid = value.toString();
		AttendanceUtil attendanceUtil = new AttendanceUtil(attendanceRepository);
		attendanceUtil.present(sid,course);
		attendanceUtil.absent(sid,course);
		model.addAttribute("Absent", attendanceUtil.totalAbsent());
		model.addAttribute("Present", attendanceUtil.totalPresent());
		model.addAttribute("TotalDay", attendanceUtil.totalDays());
		model.addAttribute("presentPercentage", attendanceUtil.presentPrecentage());
		model.addAttribute("absentPercentage", attendanceUtil.absentPercentage());
		return "StudentViewAttendance";
	}

	@GetMapping("/studentView")
	public String getBack() {
		return "studentView";
	}

	@PostMapping("/logoutStudent")
	public String logOut(HttpSession session) {
		session.invalidate();
		return "Login";
	}

}
