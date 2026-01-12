package Assignment3;

import java.util.Scanner;

public class Employee {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
        
		System.out.print("Enter Your Performance Score :- ");
		int score=read.nextInt();
		
		if(score>=75) {
			System.out.println("EXCELLENT");
		}
		else if(score>=50 && score<75) {
			System.out.println("GOOD");
		}
		else {
			System.out.println("NEED IMPROVEMENT");
		}
		read.close();
	}

}
