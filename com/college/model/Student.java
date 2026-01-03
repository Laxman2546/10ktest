package com.college.model;

import com.college.service.StudentService;

class Person{
	private String name;
	private int age;
	private Long contactNumber;

	public Person(String name, int age, Long contactNumber) {
		super();
		this.name = name;
		this.age = age;
		this.contactNumber = contactNumber;
	}
	public Person() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Long getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(Long contactNumber) {
		this.contactNumber = contactNumber;
	}
	
}



public class Student  extends Person{
	private int studentId;
	private String department;
	private String courseName;
	private double courseFee;
	public Student(String studentName, int age, Long contact,int studentId,String department,String courseName,double courseFee) {
			super(studentName,age,contact);
			this.studentId = studentId;
			this.department = department;
			this.courseName = courseName;
			this.courseFee = courseFee;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public double getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(double courseFee) {
		this.courseFee = courseFee;
	}
	Course course = new Course(courseName, department,courseFee);

	public void dispalyStudentDetails() {
		System.out.println("----Student deatails----");
		System.out.println("Name: "+this.getName());
		System.out.println("Age: "+this.getAge());
		System.out.println("Contact: "+this.getContactNumber());
		System.out.println("Student ID: "+this.getStudentId());
		System.out.println("Department: "+this.getDepartment());
		System.out.println("Course: "+this.getCourseName());
		System.out.println("Original Fee :" + this.getCourseFee());
		System.out.println("Discount Applied:" + course.isDiscountApplied(department)+"%");
		System.out.println("Final Payable Fee: "+ course.courseFee(department,courseFee));
				
	}
}

class Course{
	private String courseCode;
	private String courseTitle;
	private double courseFee;
	public Course(String courseCode, String courseTitle, double courseFee) {
		super();
		this.courseCode = courseCode;
		this.courseTitle = courseTitle;
		this.courseFee = courseFee;
	}
	public String getCourseCode() {
		return courseCode;
	}
	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}
	public String getCourseTitle() {
		return courseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	public double getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(double courseFee) {
		this.courseFee = courseFee;
	}
	public int isDiscountApplied(String department) {
		if(department.contains("it") || department.contains("IT")) {
			return 10;
		}
		return 0;
	}
	public Double courseFee(String department,double fee) {
	StudentService sc = new StudentService();	
	if(department.contains("it")|| department.contains("IT")) {
		double discountFee =sc.calculateDiscountFee(fee, 10);
		return discountFee;
	}else {
		return fee;
	}
	}
	
	

	
	
}