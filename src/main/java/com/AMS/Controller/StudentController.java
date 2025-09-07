package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.AMS.Model.Faculty;
import com.AMS.Model.Semester;
import com.AMS.Model.Student;
import com.AMS.Services.FacultyService;
import com.AMS.Services.SemesterService;
import com.AMS.Services.StudentService;
import com.AMS.util.StudentCsvDownload;


import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {
	List<Student> studentList;
	@Autowired
	private StudentService studentService;
	@Autowired
	private FacultyService facultyService;
	@Autowired
	private SemesterService semesterService;

	@GetMapping("/addStudent")
	public String getAddStudent(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("FList", facultyService.getAllFaculty());
		model.addAttribute("Slist", semesterService.getAllSemester());
		return "addStudent";
	}

	@GetMapping("/ListStudent")
	public String getListStudent(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("sList", studentService.getAllStudent());
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		return "ListStudent";
	}

	@GetMapping("/EditStudent")
	public String getEditStudent(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("sList", studentService.getAllStudent());
		return "EditStudent";
	}

	@GetMapping("/DeleteStudent")
	public String getDeleteStudent(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("sList", studentService.getAllStudent());
		return "DeleteStudent";
	}

	@PostMapping("/addStudent")
	public String PostAddStudent(@ModelAttribute Student student ,Model model) {
		
	List<Student> sList=studentService.getAllStudent();
	for(Student list:sList) {
		if(list.getPhone().equals(student.getPhone()) || list.getEmail().equals(student.getEmail()) || list.getUser().getUsername().equals(student.getUser().getUsername())){
			model.addAttribute("message", "Phone,Email and UserName Already Exist !!");
			return "addStudent";
			
		}
	}
		studentService.addStudent(student);
model.addAttribute("message", "Added Successfully !!!");
		return "addStudent";
	}

	@GetMapping("/student/delete")
	public String getDelete(@RequestParam Long id) {
		studentService.deleteStudent(id);

		return "redirect:/DeleteStudent";
	}

	@GetMapping("/student/edit")
	public String getEdit(Model model, @RequestParam Long id, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("sList", studentService.getStudentById(id));
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("semList", semesterService.getAllSemester());

		return "EditStudentForm";
	}

	@PostMapping("/Student/Update")
	public String PostUpdateStudent(@ModelAttribute Student student) {
		studentService.updateStudent(student);

		return "redirect:/EditStudent";
	}

	@PostMapping("/getfilter")
	public String getFilterStudent(@ModelAttribute Faculty faculty, @ModelAttribute Semester semester, Model model) {
		List<Student> student = studentService.getStudentFilter(faculty, semester);
		studentList = student;
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("sList", student);
		return "ListStudent";
	}

	@PostMapping("/EditFilter")
	public String getEditFilter(@ModelAttribute Faculty faculty, @ModelAttribute Semester semester, Model model) {
		List<Student> student = studentService.getStudentFilter(faculty, semester);
		model.addAttribute("sList", student);
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		return "EditStudent";
	}

	@PostMapping("/DeleteFilter")
	public String getDeleteFilter(@ModelAttribute Faculty faculty, @ModelAttribute Semester semester, Model model) {
		List<Student> student = studentService.getStudentFilter(faculty, semester);
		model.addAttribute("sList", student);
		model.addAttribute("fList", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		return "DeleteStudent";
	}

	@GetMapping("/csv")
	public ModelAndView csv() {

		ModelAndView mv = new ModelAndView();
		mv.addObject("sList", studentList);
		mv.setView(new StudentCsvDownload());
		return mv;

	}
}
