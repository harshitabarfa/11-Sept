package com.Ass.StudentCourse;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "StudentCourse")
public class StudentCourse {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	@Column(nullable = false)
	private String name;
	@Column(unique = true)
	private String email;
	int age;
	private String course;
	private String status;
	private double feespaid;

	public long getId() {
		return id;
	}

	public void setId(long id) {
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getFeespaid() {
		return feespaid;
	}

	public void setFeespaid(double feespaid) {
		this.feespaid = feespaid;
	}

	public StudentCourse() {
		super();
	}

	public StudentCourse(String name, String email, int age, String course, String status, double feespaid) {
		super();
		this.name = name;
		this.email = email;
		this.age = age;
		this.course = course;
		this.status = status;
		this.feespaid = feespaid;
	}

	@Override
	public String toString() {
		return "StudentCourse [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + ", course=" + course
				+ ", status=" + status + ", feespaid=" + feespaid + "]";
	}
}
