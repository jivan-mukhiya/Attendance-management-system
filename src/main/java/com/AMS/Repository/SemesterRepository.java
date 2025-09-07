package com.AMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AMS.Model.Semester;

@Repository
public interface SemesterRepository extends JpaRepository<Semester, Short> {

}
