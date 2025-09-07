package com.AMS.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Course {

	@Id
	@Column(unique = true)
	private String Cid;

	private String courseName;

	@ManyToOne
	@JoinColumn(name = "Sem_id")
	private Semester semester;

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	public Faculty getFaculty() {
		return faculty;
	}

	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}

	@ManyToOne
	@JoinColumn(name = "fid")
	private Faculty faculty;

	@ManyToOne
	@JoinColumn(name = "tid")
	private Teacher teacher;

	public String getCid() {
		return Cid;
	}

	public void setCid(String cid) {
		this.Cid = cid;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}

}
