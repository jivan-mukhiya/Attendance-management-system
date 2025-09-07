package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Attendance;
import com.AMS.Model.Course;
import com.AMS.Model.Student;
import com.AMS.Model.Teacher;
import com.AMS.Repository.AttendanceRepository;
import com.AMS.Repository.CourseRepository;
import com.AMS.Repository.TeacherRepository;
import com.AMS.Services.AttendanceService;
import com.AMS.Services.CourseService;
import com.AMS.Services.FacultyService;
import com.AMS.Services.SemesterService;
import com.AMS.Services.StudentService;
import com.AMS.util.Date;

import jakarta.servlet.http.HttpSession;

@Controller
public class TeacherViewController {
	@Autowired
	private AttendanceRepository attendanceRepository;
	@Autowired
	private AttendanceService attendanceService;
	@Autowired
	private StudentService studentService;
	@Autowired
	private FacultyService facultyService;
	@Autowired
	private SemesterService semesterService;

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private CourseService courseService;

	@Autowired
	private TeacherRepository teacherRepository;

	Date date = new Date();
	String today = Date.getDate();

	@GetMapping("/addAttendance")
	public String getAddAdttendance(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		String username = (String) session.getAttribute("username");
		String password = (String) session.getAttribute("password");

		Teacher value = teacherRepository.findByUserUsernameAndUserPassword(username, password);

		long tid = value.getTid();
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());

		model.addAttribute("Teacher", courseService.getCourseNamesByTeacherId(tid));
		return "addAttendance";
	}

	@PostMapping("/filter")
	public String getFilteredData(@RequestParam String course, Model model, HttpSession session) {
		Course data = courseRepository.findByCourseName(course);

		
		List<Student> filteredData = studentService.getFilteredData(data.getFaculty(), data.getSemester(), data);
		model.addAttribute("sList", filteredData);
		model.addAttribute("date", today);
		model.addAttribute("faculty", data.getFaculty().getFname());
		model.addAttribute("semester", data.getSemester().getSemester());
		session.setAttribute("semester", data.getSemester().getSemester());
		session.setAttribute("faculty", data.getFaculty().getFname());
		session.setAttribute("course", data.getCourseName());
		
		return "addAttendance";
	}

	@PostMapping("/data")
	public String saveAttendance(@RequestBody List<List<String>> data, Model model, HttpSession session) {
		String faculty = (String) session.getAttribute("faculty");
		String semester = (String) session.getAttribute("semester");
		String course = (String) session.getAttribute("course");
		if (data != null) {
			for (List<String> rowData : data) {
				Attendance attendance = new Attendance();
				attendance.setSid(rowData.get(0));
				attendance.setDate(rowData.get(1));
				attendance.setName(rowData.get(2));
				attendance.setStaus(rowData.get(3));
				attendance.setSemester(semester);
				attendance.setFaculty(faculty);
				attendance.setCourseTitle(course);

				attendanceRepository.save(attendance);
			}
			model.addAttribute("message", "Added Successful !!!");
			return "TeacherView";
		}
		model.addAttribute("message", "Added Unsuccessful !!");
		return "TeacherView";

	}

	@GetMapping("/TeacherView")
	public String getTeacherView() {
		return "TeacherView";
	}

	@GetMapping("/EditAttendance")
	public String getEditTeacher(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		String username = (String) session.getAttribute("username");
		String password = (String) session.getAttribute("password");
		Teacher value = teacherRepository.findByUserUsernameAndUserPassword(username, password);
		long tid = value.getTid();

		model.addAttribute("Teacher", courseService.getCourseNamesByTeacherId(tid));
		return "EditAttendance";
	}

	@PostMapping("/Edit")
	public String filterByDateAndSid(@RequestParam String date, @RequestParam String course, Model model,
			HttpSession session) {
		List<Attendance> data = attendanceRepository.findByDateAndCourseTitle(date, course);
		
		if (data == null) {
			model.addAttribute("Message", "Not found !!");
			return "EditAttendance";
		}
		model.addAttribute("Edit", data);
		model.addAttribute("date", today);
		for (Attendance Adata : data) {
			if (Adata.getCourseTitle().equals(course)) {
				model.addAttribute("semester", Adata.getSemester());
				model.addAttribute("faculty", Adata.getFaculty());
				model.addAttribute("course", course);
			}
		}

		 

		return "EditAttendance";
	}

	@PostMapping("/update")
	public String updateAttendance(@RequestBody List<List<String>> data, HttpSession session) {

		for (List<String> value : data) {
			long id = Long.parseLong(value.get(4));
			Attendance attendance = new Attendance();
			attendance.setId(id);
			attendance.setSid(value.get(0));
			attendance.setDate(value.get(1));
			attendance.setName(value.get(2));
			attendance.setStaus(value.get(3));
			attendance.setCourseTitle(value.get(7));
			attendance.setFaculty(value.get(6));
			attendance.setSemester(value.get(5));
			attendanceService.updateAttendance(attendance);
		}

		return "TeacherView";
	}

	@PostMapping("/logoutTeacher")
	public String logOut(HttpSession session) {
		session.invalidate();
		return "Login";
	}

}
