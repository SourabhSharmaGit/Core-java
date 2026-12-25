package com.infoviaan.basics;

public class PracticeSwitchCase {

	public static void main(String[] args) {
		
		// 1. WAP to print Day of week names
		System.out.println();
		System.out.println("1. WAP to print Day of week names");
		
		int day = 2;
		
		switch (day) {
		case 1:
			System.out.println("Sunday");
			break;

		case 2:
			System.out.println("Monday");
			break;
		case 3:
			System.out.println("Tuesday");
			break;
		case 4:
			System.out.println("Wednesday");
			break;
		case 5:
			System.out.println("Thursday");
			break;
		case 6:
			System.out.println("Friday");
			break;
		case 7:
			System.out.println("Saturday");
			break;

		default:
			System.out.println("Please enter Day from 1 to 7");
			break;
		}
		
		// 2. WAP to print total Number of days in month
		System.out.println();
		System.out.println("2. WAP to print total Number of days in month");
		
		
		String input = "totalDays";
		
		int month = 12;
		
		switch (month) {
		case 9:
		case 4:
		case 6:
		case 11:
			System.out.println("There is 30 days in this month");
			break;
		
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("There is 31 days in this month");
			break;
		case 2:
			System.out.println("There is 28/29 days in this month");
			break;
		default:
			System.out.println("Please enter Day from 1 to 12");
			break;
		}
		
		//3. WAP to check alphabet is vowel or consonent
		System.out.println();
		System.out.println("3. WAP to check alphabet is vowel or consonent");
		
		char character = 't';

		switch (character) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u': {
			System.out.println(character + " is Vowel");
		}
			break;
		default:
			System.out.println(character + " is a Constant");
		}
		
		//4. WAP to find Minimum and Maximum between two numbers
		System.out.println();
		System.out.println("4. WAP to find Minimum and Maximum between two numbers");
		
		int number1 = 333, number2 = 3223;
		
		int MaxMin = number1 > number2 ? 1 :(number1 == number2 ? 3 : 2);
		switch (MaxMin) {
		case 1:
			System.out.println(number1+" is Maximum");
			System.out.println(number2+" is Minimum1");
			break;
		
		case 2:
			System.out.println(number2+" is Maximum");
			System.out.println(number1+" is Minimum2");
			break;
		
		case 3:
			System.out.println("Both are equal");
			break;
		}
		
		//5. WAP to check Number is even or odd 
		System.out.println();
		System.out.println("5. WAP to check Number is even or odd");
		
		int number = 232;

		switch (number % 2) {
		case 0:
			System.out.println("Number is even");
			break;
		case 1:
			System.out.println("Number is odd");
			break;
		default :
			System.out.println("Invalid number");
		}
		
		//6.WAP to check whether number is Positive, Negative or ZERO
		System.out.println();
		System.out.println("6.WAP to check whether number is Positive, Negative or ZERO");
		
	
		int num = 20;
		
		int check = num>0 ? 1 : (num < 0 ? -1 : 0);
		
		switch (check) {
		case 1:
			System.out.println("");
			break;

		default:
			break;
		}
		
	}
}
