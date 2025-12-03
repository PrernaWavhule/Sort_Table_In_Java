package com.prerna.module;

import java.sql.Date;

public class Student {
	private int id;
	private String name;
	private String department;
	private String year;
	private float gpa;
	private Date enroll_date;
	private String email;
	private Status status;
	
	public Student() {
		
	}

	public Student(int id, String name, String department, String year, float gpa, Date enroll_date, String email,
			Status status) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.year = year;
		this.gpa = gpa;
		this.enroll_date = enroll_date;
		this.email = email;
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getEnroll_date() {
		return enroll_date;
	}

	public void setEnroll_date(Date enroll_date) {
		this.enroll_date = enroll_date;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public float getGpa() {
		return gpa;
	}

	public void setGpa(float gpa) {
		this.gpa = gpa;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", department=" + department + ", year=" + year + ", gpa=" + gpa
				+ ", enroll_date=" + enroll_date + ", email=" + email + ", status=" + status + "]";
	}

}
