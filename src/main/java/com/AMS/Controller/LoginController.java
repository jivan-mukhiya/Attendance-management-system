package com.AMS.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.AMS.Model.User;
import com.AMS.Repository.UserRepository;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	private UserRepository userRepo;

	@GetMapping({ "/Login", "/" })
	public String getLogin() {
		return "Login";

	}

	@PostMapping("/adminForm")
	public String postLoin(@ModelAttribute User user, Model model, HttpSession session) {

		session.setAttribute("username", user.getUsername());
		session.setAttribute("password", user.getPassword());
		User us = userRepo.findByUsernameAndPassword(user.getUsername(), user.getPassword());

		if (us != null && us.getRoleName().equals("Admin")) {
			session.setAttribute("User", us);
			session.setMaxInactiveInterval(200);
			return "AdminHome";
		} else if (us != null && us.getRoleName().equals("Teacher")) {
			session.setAttribute("User", us);
			session.setMaxInactiveInterval(200);
			return "TeacherView";
		} else if (us != null && us.getRoleName().equals("Student")) {
			session.setAttribute("User", us);
			session.setMaxInactiveInterval(200);
			return "studentView";
		} else {
			model.addAttribute("message", "User Not Found !!");
			return "Login";
		}
	}

	@PostMapping("/logout")
	public String getLogout(HttpSession session) {
		session.invalidate();
		return "Login";
	}

}
