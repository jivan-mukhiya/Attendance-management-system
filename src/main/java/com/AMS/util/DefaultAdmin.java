package com.AMS.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.AMS.Model.User;
import com.AMS.Repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DefaultAdmin {
	
	/*@Autowired
	private UserRepository userRepo;

	@PostConstruct
	public void createDefaultAdmin() {
		if(userRepo.findByUsername("admin")==null) {
			User admin = new User();
			admin.setUsername("admin");
			admin.setPassword("admin123");
			admin.setRoleName("Admin");
			userRepo.save(admin);
		}
		
	}*/
}
