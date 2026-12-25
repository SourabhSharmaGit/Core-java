package com.infoviaan.basics;

public class MaxValue {

	public static void main(String[] args) {
		int a = 500, b = 60, c = 300;
		
		if (a>b) {
			if(a>c) {
				System.out.println(a + " is Greater");
			}else {
				if(c>b){
					System.out.println(c + " is Greater");
					
				}
			}
		}else {
			if(b>c) {
				System.out.println(b + " is Greater");
			}else {
				System.out.println(c + " is Greater");
			}
		}
	}
}
