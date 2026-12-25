package com.infoviaan.basics;

public class BillGenerate {

	//Ladder if else practice
	
	public static void main(String[] args) {
		int unit, amount, totalAmt;

		unit = -800;
		
		
		if (unit >= 0 && unit <= 100) {

			totalAmt = unit * 5;


			System.out.println("Unit rates ₹5/Unit");
			System.out.println("Total Amount = ₹" + totalAmt +" for "+ unit +" Units");
		} else if (unit > 100 && unit <= 200) {

			totalAmt = unit * 8;


			System.out.println("Unit rates ₹8/Unit");
			System.out.println("Total Amount = ₹" + totalAmt +" for "+ unit +" Units");

		} else if (unit > 200 && unit <= 300) {

			totalAmt = unit * 10;

			System.out.println("Unit rates ₹10/Unit");
			System.out.println("Total Amount = ₹" + totalAmt +" for "+ unit +" Units");

		} else if (unit > 300) {

			totalAmt = unit * 15;
			
			System.out.println("Unit rates ₹15/Unit");
			System.out.println("Total Amount = ₹" + totalAmt +" for "+ unit +" Units");

		} else {
			System.out.println("Please enter Valid Unit reading");
		}

	}
}
