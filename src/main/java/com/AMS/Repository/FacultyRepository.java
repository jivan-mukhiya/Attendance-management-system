package com.AMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AMS.Model.Faculty;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Short> {

}
