package com.AMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AMS.Model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Short> {

}
