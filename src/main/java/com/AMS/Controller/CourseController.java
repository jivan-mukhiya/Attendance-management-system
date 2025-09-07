package com.AMS.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Course;
import com.AMS.Services.CourseService;
import com.AMS.Services.FacultyService;
import com.AMS.Services.SemesterService;
import com.AMS.Services.TeacherService;

@Controller
public class CourseController {

	@Autowired
	private FacultyService facultyService;
	@Autowired
	private SemesterService semesterService;

	@Autowired
	private TeacherService teacherService;

	@Autowired
	private CourseService courseService;

	@GetMapping("/AssignCourse")
	public String getAssignCourse(Model model) {

		model.addAttribute("FList", facultyService.getAllFaculty());
		model.addAttribute("Slist", semesterService.getAllSemester());
		model.addAttribute("Tlist", teacherService.getAllTeacher());
		return "AssignCourse";
	}

	@PostMapping("/Assign")
	public String postAssignCourse(@ModelAttribute Course course, Model model) {

		courseService.assignCourse(course);
		return "AssignCourse";
	}

	@GetMapping("/ListCourse")
	public String getCourseList(Model model) {
		model.addAttribute("Clist", courseService.findAllCourse());
		return "ListCourse";
	}

	@GetMapping("/Course/edit")
	public String getEdit(Model model, @RequestParam String id) {
		model.addAttribute("faculty", facultyService.getAllFaculty());
		model.addAttribute("sem", semesterService.getAllSemester());
		model.addAttribute("teacher", teacherService.getAllTeacher());
		model.addAttribute("clist", courseService.getByCid(id));
		return "EditCourse";
	}

	@PostMapping("/Course/update")
	public String updateCourse(@ModelAttribute Course course) {
		courseService.updateCourse(course);

		return "redirect:/ListCourse";
	}

	@GetMapping("/Course/delete")
	public String getDelete(@RequestParam String id) {
		courseService.deleteCourse(id);

		return "redirect:/ListCourse";
	}
}
