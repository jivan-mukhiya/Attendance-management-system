package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.AMS.Model.Attendance;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Services.AttendanceService;
import com.AMS.Services.CourseService;
import com.AMS.Services.FacultyService;
import com.AMS.Services.SemesterService;
import com.AMS.util.AttendanceCsvDownload;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

	private List<Attendance> attendance;
	@Autowired
	private AttendanceRepository attendanceRepository;

	@Autowired
	private FacultyService facultyService;
	@Autowired
	private SemesterService semesterService;

	@Autowired
	private CourseService courseService;

	@Autowired
	private AttendanceService attendanceService;

	@GetMapping("/AdminHome")
	public String getHome(HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		return "AdminHome";
	}

	@GetMapping("/admin")
	public String getAdmin(HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		return "Admin";
	}

	@GetMapping("/teacher")
	public String getTeacher(HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		return "Teacher";
	}

	@GetMapping("/student")
	public String getStudent(HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		return "Student";
	}

	@GetMapping("/Course")
	public String getCourse() {
		return "Course";
	}

	@GetMapping("/AttendanceViewAdmin")
	public String getAttendance(Model model) {
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("course", courseService.findAllCourse());
		model.addAttribute("Alist", attendanceService.findAllAttendance());
		return "AttendanceViewAdmin";
	}

	@PostMapping("/attendanceFilter")
	public String postAttendanceFilter(Model model, @RequestParam String faculty, @RequestParam String semester,
			@RequestParam String courseName, @RequestParam String date) {
		List<Attendance> AttendanceList = attendanceRepository.findByFacultyAndSemesterAndCourseTitleAndDate(faculty,
				semester, courseName, date);
		attendance = AttendanceList;
		model.addAttribute("faculty", faculty);
		model.addAttribute("semester", semester);
		model.addAttribute("Alist", AttendanceList);
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("course", courseService.findAllCourse());
		return "AttendanceViewAdmin";
	}

	@GetMapping("/AttendanceCsv")
	public ModelAndView csv() {

		ModelAndView mv = new ModelAndView();
		mv.addObject("aList", attendance);
		mv.setView(new AttendanceCsvDownload());
		return mv;

	}
	
}
