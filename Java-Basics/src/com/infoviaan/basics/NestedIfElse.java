package com.infoviaan.basics;

public class NestedIfElse {

	public static void main(String[] args) {
		
//Check the student is passed, failed or passed in first division
		
		int marks = 15; 
		if(marks >= 33) {
			if(marks >= 60) {
				System.out.println("Student passed in First Division");
			}else {
				System.out.println("Student is Passed");
			}
		}else {
			System.out.println("Student is failed");
		}
		

		
	}
}
