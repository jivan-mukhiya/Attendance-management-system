package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Course;
import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;
import com.AMS.Model.Student;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Repository.CourseRepository;
import com.AMS.Services.FacultyService;
import com.AMS.Services.SemesterService;
import com.AMS.Services.StudentService;
import com.AMS.util.AttendanceUtil;

import jakarta.servlet.http.HttpSession;

@Controller
public class ReportGenerator {

	@Autowired
	private StudentService service;

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private AttendanceRepository attendanceRepository;

	@Autowired
	private FacultyService facultyService;
	@Autowired
	private SemesterService semesterService;

	private long StudentId;
	private String stdId;

	@GetMapping("/report")
	public String getReport(Model model) {
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("list", service.getAllStudent());
		return "Report";
	}

	@GetMapping("/Admin/Report")
	public String getReportGenerator(@RequestParam Long id, Model model, HttpSession session) {

		StudentId = id;
		stdId = id.toString();
		Student student = service.getStudentById(id);
		List<Course> list = courseRepository.findBySemesterAndFaculty(student.getSemester(), student.getFaculty());
		model.addAttribute("course", list);
		return "ReportView";
	}

	@PostMapping("/filterCourse")
	public String postreport(@RequestParam String course, Model model) {
		Student student = service.getStudentById(StudentId);
		List<Course> list = courseRepository.findBySemesterAndFaculty(student.getSemester(), student.getFaculty());
		model.addAttribute("course", list);
		AttendanceUtil attendanceUtil = new AttendanceUtil(attendanceRepository);
		attendanceUtil.present(stdId, course);
		attendanceUtil.absent(stdId, course);
		model.addAttribute("Absent", attendanceUtil.totalAbsent());
		model.addAttribute("Present", attendanceUtil.totalPresent());
		model.addAttribute("TotalDay", attendanceUtil.totalDays());
		model.addAttribute("presentPercentage", attendanceUtil.presentPrecentage());
		model.addAttribute("absentPercentage", attendanceUtil.absentPercentage());
		return "ReportView";
	}

	@GetMapping("/Report")
	public String getBack() {
		return "redirect:/Report";
	}

	@PostMapping("/studentFilter")
	public String postStudentFilter(Model model, @ModelAttribute Semester semester, @ModelAttribute Faculty faculty) {
		model.addAttribute("list", service.getStudentFilter(faculty, semester));
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());

		return "Report";
	}
}
