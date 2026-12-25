package com.infoviaan.basics;

import java.util.Scanner;

public class PracticeIfElse {

	public static void main(String[] args) {

		// Check whether two integers are Equal or Not

		System.out.println("Q.1 : Check whether two integers are Equal or Not");

		int a = 3, b = 3;
		if (a == b) {
			System.out.println("Both are equal");
		} else {
			System.out.println("Both are not equal");
		}

		// Givan number is even or odd

		System.out.println();
		System.out.println("Q.2 : Givan number is even or odd");

		int c = 22;

		if (c % 2 == 0) {
			System.out.println(c + " is an even number");
		} else {
			System.out.println(c + "is an Odd number");
		}

		// Check number is positive or negative

		System.out.println();
		System.out.println("Q.3: Check number is positive or negative");

		int d = -27;
		if (d >= 0) {
			System.out.println(d + " is Positive number");
		} else {
			System.out.println(d + " is a Negative number");
		}

		System.out.println();
		System.out.println("4: Check given Year is leap or Not ?");
		int year = 2001;
		if (year % 4 == 0 && (year % 400 == 0 || year % 100 != 0)) {
			System.out.println(year + " leap year..");
		} else {
			System.out.println(year + " not leap year");
		}

		// Candidate is eligible for Vote or Not

		System.out.println();
		System.out.println("5: Candidate is eligible for Vote or Not ");

		int age = 20;

		if (age >= 18) {
			System.out.println("Eligible for Vote");
		} else {
			System.out.println("Not Eligible for Vote");
		}

		// Categories the height of person

		System.out.println();
		System.out.println("6: Categories the height of person");

		double height = 168;

		if (height >= 182.82) {
			System.out.println("Person is 6 feet or above");
		} else {
			System.out.println("Person is below 6 feet");
		}

		// 7: Largest between three numbers

		System.out.println();
		System.out.println("7: Largest between three numbers");

		int e = 5, f = 8, g = 7;

		if (e > f) {
			if (e > g) {
				System.out.println(e + " is Largest");
			} else {
				System.out.println(g + " is Largest");
			}
		} else if (f > g) {
			System.out.println(f + " is Largest");
		} else {
			System.out.println(g + " is Largest");
		}

		// 8: Calculate root of Quadratic Equation
		// 9: WAP to read roll-no, name, marks of three subject and calculate the
		// total,percentage, grade and result

		System.out.println();
		System.out.println("9: calculate the total,percentage, grade and result");

		int rollNo = 101, phy = 48, bio = 18, maths = 34;
		String name = "Avinash";
		double percentage, total;
		char firstGrade = 'A', secondGrade = 'B', thirdGrade = 'C';

		total = phy + bio + maths;
		percentage = (total / 300) * 100;

		if (bio != 0 && phy != 0 && maths != 0) {

			if (bio < 33 || (phy < 33 || maths < 33)) {
				System.out.println("Roll no.: " + rollNo);
				System.out.println("Name: " + name);
				System.out.println("Result: Compartment");

			}

			else if (percentage >= 60) {
				System.out.println("Roll no.: " + rollNo);
				System.out.println("Name: " + name);
				System.out.println("Total Marks: " + total);
				System.out.println("Percentage: " + percentage);
				System.out.println("Result: Pass");
				System.out.println("Grade: " + firstGrade);

			} else if (percentage < 60 && percentage >= 50) {
				System.out.println("Roll no.: " + rollNo);
				System.out.println("Name: " + name);
				System.out.println("Total Marks: " + total);
				System.out.println("Percentage: " + percentage);
				System.out.println("Result: Pass");
				System.out.println("Grade: " + secondGrade);

			} else if (percentage < 50 && percentage >= 33) {
				System.out.println("Roll no.: " + rollNo);
				System.out.println("Name: " + name);
				System.out.println("Total Marks: " + total);
				System.out.println("Percentage: " + percentage);
				System.out.println("Result: Pass");
				System.out.println("Grade: " + thirdGrade);

			}

		} else {
			System.out.println("Roll no.: " + rollNo);
			System.out.println("Name: " + name);
			System.out.println("Result: Fail");

		}

		// 10: WAP to read temp in C and show a suitable massage
		System.out.println();
		System.out.println("10: WAP to read temp in C and show a suitable massage");

		int C = 13;

		if (C < 0) {
			System.out.println("Freezing weather");

		} else if (C >= 0 && C <= 10) {
			System.out.println("Very cold weather");

		} else if (C >= 10 && C <= 20) {
			System.out.println("Cold weather");

		} else if (C >= 20 && C <= 30) {
			System.out.println("Normal / Pleasant temperature");

		} else if (C >= 30 && C <= 40) {
			System.out.println("It's hot");

		} else {
			System.out.println("It's very hot");

		}

		// 11: WAP to check whether a triangle is Equilateral , Isosceles or Scalene

		// Equilateral Triangle: All three sides are equal
		// Isosceles Triangle: Any two sides are equal
		// Scalene Triangle: All three sides have different lengths
		System.out.println();
		System.out.println("11: WAP to check whether a triangle is Equilateral , Isosceles or Scalene");

		int side1 = 12, side2 = 11, side3 = 11;

		if (side1 == side2 && side2 == side3) {
			System.out.println("Triangle is Equilateral.");
			
		} else if (side1 == side2 || side2 == side3 || side1 == side3) { 
			System.out.println("Triangle is Isosceles.");
			
		} else {
			System.out.println("Triangle is Scalene.");
			
		}
		
		//12: WAP to check whether a character is Alphabet, digit or an Special character
		System.out.println();
		System.out.println("12: WAP to check whether a character is Alphabet, digit or an Special character");
		
		char ch = '@';
		
		if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
			System.out.println(ch + " is an Alphabet");
		}
		else if (ch >= '0' && ch <= '9') {
			System.out.println(ch + " is a Digit");
			
		}else {
			System.out.println(ch + " is an Special Character");
		}
		
		//13: WAP to check whether an Alphabet is Vowel or Consonant
		System.out.println();
		System.out.println("13: WAP to check whether an Alphabet is Vowel or Consonant");
		
		char character = 'J';
		
		if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u'||
				character == 'A' || character == 'E' || character == 'I' || character == 'O' || character == 'U') {
			
			System.out.println(character + " is Vowel");
			
		}else {
			System.out.println(character + " is Consonant");
		}
		
		// 14 : WAP to calculate Profit or Loss in a Transaction
		System.out.println();
		System.out.println("14 : WAP to calculate Profit or Loss in a Transaction");
		
		int buy = 200, sell = 200, pofit, loss;
		
		int tx = sell - buy;
		
		if(tx > 0) {
			System.out.println("Profit Amt: "+ tx);
		
		}else if (tx < 0) {
			System.out.println("Loss Amt: "+ tx);
			
		}else {
			System.out.println("Not Loss or Profit");
		}
		
		// 15: WAP to Find Maximum and Minimum of two Numbers
		
		System.out.println();
		System.out.println("15: WAP to Find Maximum and Minimum of two Numbers");
		
		int num = 20;
		
		//16: Check Triangle is Valid or not using sides
		System.out.println();
		System.out.println("16: Check Triangle is Valid or not using sides");
		
		// Valid Triangle Check: The sum of any two sides must be strictly greater than
		// the third side (a + b > c, a + c > b, b + c > a).
		
		int firstSide = 23, secondSide = 23, thirdSide = 0;
		
		if((firstSide + secondSide) > thirdSide && (firstSide + thirdSide) > secondSide &&
				(secondSide + thirdSide) > firstSide) {
			System.out.println("This is a Valid Triangle");
		}else {
			System.out.println("Not a Valid Triangle");
		}
		
		
		//17: WAP to take value of length and width of a Rectangle from user and check if it id Square or not
		
		System.out.println();
		System.out.println("17: WAP to take value of length and width of a Rectangle from user and check if it id Square or not");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length: ");
		int length = sc.nextInt();
		
		System.out.println("Enter width: ");
		int width  = sc.nextInt();
		if(length == width) {
			System.out.println("It is a Square");
		}else {
			System.out.println("It is a Rectangle");
		}
		
	}

}
