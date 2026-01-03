package com.college.service;

public class StudentService {
	public double calculateDiscountFee(double fee,int percentage) {
		double discountFee = fee-(fee*0.1);
		return discountFee;
	}
};
