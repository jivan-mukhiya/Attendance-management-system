package com.AMS.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AMS.Model.Admin;
import com.AMS.Repository.AdminRepository;
import com.AMS.Services.AdminService;

@Service
public class AdminImpl implements AdminService {
	@Autowired
	private AdminRepository adminRepository;

	@Override
	public void addAdmin(Admin admin) {
		adminRepository.save(admin);

	}

	@Override
	public void deleteAdmin(int Aid) {

		adminRepository.deleteById(Aid);
	}

	@Override
	public void updateAdmin(Admin admin) {
		adminRepository.save(admin);

	}

	@Override
	public Admin getAdminById(int Aid) {

		return adminRepository.findById(Aid).get();
	}

	@Override
	public List<Admin> getAllAdmin() {

		return adminRepository.findAll();
	}

}
