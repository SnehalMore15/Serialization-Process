package com.SerializationProcess;

import java.io.Serializable;

public class Student implements Serializable {
	private static final long serialVersionUID = 1L;

	int studId;
	String name;
	String city;
	double fees;
	int age;
	String course;
	String college;
	long mobile;
	char gender;
	float percentage;
	String email;
	String address;
	int rollNo;
	boolean isPassed;
	double marks;

	public Student(int studId, String name, String city, double fees, int age, String course, String college,
			long mobile, char gender, float percentage, String email, String address, int rollNo, boolean isPassed,
			double marks) {

		super();

		this.studId = studId;
		this.name = name;
		this.city = city;
		this.fees = fees;
		this.age = age;
		this.course = course;
		this.college = college;
		this.mobile = mobile;
		this.gender = gender;
		this.percentage = percentage;
		this.email = email;
		this.address = address;
		this.rollNo = rollNo;
		this.isPassed = isPassed;
		this.marks = marks;
	}
}
