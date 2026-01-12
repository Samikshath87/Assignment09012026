package Assignment3;

import java.util.Scanner;

public class NumberChecker {

	public static void main(String[] args) {
 
		Scanner read=new Scanner(System.in);
		
		System.out.println("Enter a Number :- ");
		int num=read.nextInt();
		
		if(num<0) {
			System.out.println("NEGATIVE");
		}
		else if(num>0) {
			System.out.println("POSITIVE");
		}
		else {
			System.out.println("ZERO");
		}
		read.close();

	}

}
