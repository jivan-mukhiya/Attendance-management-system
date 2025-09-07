package com.AMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AMS.Model.Admin;
import com.AMS.Services.AdminService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminViewController {

	@Autowired
	private AdminService adminService;

	@GetMapping("/addAdmin")
	public String getAddAdmin(HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		return "addAdmin";
	}

	@GetMapping("/DeleteAdmin")
	public String getDeleteAdmin(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("Alist", adminService.getAllAdmin());
		return "DeleteAdmin";
	}

	@GetMapping("/EditAdmin")
	public String getEditAdmin(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("Alist", adminService.getAllAdmin());

		return "EditAdmin";
	}

	@GetMapping("/ListAdmin")
	public String getLsitAdmin(Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("Alist", adminService.getAllAdmin());

		return "ListAdmin";
	}

	@PostMapping("/addAdminForm")
	public String PostAddAdmin(@ModelAttribute Admin admin,Model model) {
		List<Admin> Alist=adminService.getAllAdmin();
		for(Admin list:Alist) {
			if(list.getPhone().equals(admin.getPhone()) || list.getEmail().equals(admin.getEmail()) || list.getUser().getUsername().equals(admin.getUser().getUsername())) {
				model.addAttribute("message", "Phone,Email and UserName already Exist !!!");
				return"addAdmin";
			}
		}
		
		adminService.addAdmin(admin);
		model.addAttribute("message", "Added Successfuly !!!");
		return "addAdmin";
	}

	@GetMapping("/Admin/Delete")
	public String getDelete(@RequestParam int id) {
		adminService.deleteAdmin(id);
		
		return "redirect:/DeleteAdmin";
	}

	@GetMapping("/Admin/Edit")
	public String getEdit(@RequestParam int id, Model model, HttpSession session) {
		if (session.getAttribute("User") == null) {
			return "Login";
		}
		model.addAttribute("Alist", adminService.getAdminById(id));
		return "EditAdminForm";
	}

	@PostMapping("/Admin/Update")
	public String PostUpdateAdmin(@ModelAttribute Admin admin) {
		adminService.updateAdmin(admin);
		return "redirect:/EditAdmin";
	}
}
