package com.infoviaan.basics;

public class SwitchCase {

	// Check char is vowel or constant

	public static void main(String[] args) {

		char character = 'a';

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

		// Check number is even or odd

		int number = 23;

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
	}

}
