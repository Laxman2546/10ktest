package com.college.app;

import java.util.Scanner;
import com.college.model.*;
public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your name : ");
		String studentName = sc.nextLine();
		System.out.print("Enter Age:");
		int age = sc.nextInt();
		System.out.print("Enter Contact number:");
		long contact = sc.nextLong();
		System.out.print("Enter Student Id: ");
		int studentId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Department: ");
		String department = sc.nextLine();
		System.out.print("Enter Course Name: ");
		String courseName = sc.nextLine();
		System.out.print("Enter Course Fee: ");
		double courseFee = sc.nextDouble();
		Student student = new Student(studentName,age,contact, studentId, department, courseName,courseFee);
		student.dispalyStudentDetails();
		sc.close();
	}

}
