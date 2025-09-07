package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Teacher;
import com.AMS.Services.DepartmentService;
import com.AMS.Services.TeacherService;

import jakarta.servlet.http.HttpSession;

@Controller
public class TeacherController {
	@Autowired
	private TeacherService teacherService;

	@Autowired
	private DepartmentService departmentService;

	@GetMapping("/addTeacher")
	public String getAddTeacher(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("dlist", departmentService.getAllDepartment());
		return "addTeacher";
	}

	@GetMapping("/ListTeacher")
	public String getTeacherList(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("dlist", departmentService.getAllDepartment());
		model.addAttribute("tlist", teacherService.getAllTeacher());
		return "ListTeacher";
	}

	@GetMapping("/EditTeacher")
	public String getEditTeacher(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("dlist", departmentService.getAllDepartment());
		model.addAttribute("tlist", teacherService.getAllTeacher());
		return "EditTeacher";
	}

	@GetMapping("/DeleteTeacher")
	public String getDeleteTeacher(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("dlist", departmentService.getAllDepartment());
		model.addAttribute("tlist", teacherService.getAllTeacher());
		return "DeleteTeacher";
	}

	@PostMapping("/addTeacher")
	public String postTeacher(@ModelAttribute Teacher teacher,Model model) {
		List<Teacher> tList= teacherService.getAllTeacher();
		
		for(Teacher list:tList) {
			if(list.getPhone().equals(teacher.getPhone()) || list.getEmail().equals(teacher.getEmail()) || list.getUser().getUsername().equals(teacher.getUser().getUsername())) {
				model.addAttribute("message","Phone,Email and UserName Already exist !!");
				return "addTeacher";
			}
			
		}
		teacherService.addTeacher(teacher);
		model.addAttribute("message","Added Successfully !!");
		return "addTeacher";
	}

	@GetMapping("/teacher/delete")
	public String getTeacherDelete(@RequestParam int id) {

		teacherService.deleteTeacher(id);
		return "redirect:/DeleteTeacher";
	}

	@GetMapping("/teacher/edit")
	public String getTeacherEdit(@RequestParam int id, Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("tlist", teacherService.getTeacherById(id));
		model.addAttribute("dlist", departmentService.getAllDepartment());
		return "EditTeacherForm";
	}

	@PostMapping("/Teacher/Update")
	public String PostTeacherEdit(@ModelAttribute Teacher teacher) {
		teacherService.updateTeacher(teacher);
		return "redirect:/EditTeacher";
	}

	@PostMapping("/teacherFilter")
	public String getTeacherByDepartment(@ModelAttribute Teacher teacher, Model model) {
		List<Teacher> list = teacherService.findByDepartment(teacher.getDepartment());
		model.addAttribute("dlist", departmentService.getAllDepartment());
		model.addAttribute("tlist", list);
		return "ListTeacher";
	}

	@PostMapping("/teacherFilterEdit")
	public String getEditFilter(@ModelAttribute Teacher teacher, Model model) {
		List<Teacher> list = teacherService.findByDepartment(teacher.getDepartment());
		model.addAttribute("dlist", departmentService.getAllDepartment());
		model.addAttribute("tlist", list);
		return "EditTeacher";
	}

	@PostMapping("/deleteFilter")
	public String getDeleteFilter(@ModelAttribute Teacher teacher, Model model) {
		List<Teacher> list = teacherService.findByDepartment(teacher.getDepartment());
		model.addAttribute("tlist", list);
		model.addAttribute("dlist", departmentService.getAllDepartment());
		return "DeleteTeacher";
	}

}
