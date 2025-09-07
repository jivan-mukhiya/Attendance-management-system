package com.AMS.Services;

import java.util.List;

import com.AMS.Model.Admin;

public interface AdminService {

	void addAdmin(Admin admin);

	void deleteAdmin(int Aid);

	void updateAdmin(Admin admin);

	Admin getAdminById(int Aid);

	List<Admin> getAllAdmin();
}
