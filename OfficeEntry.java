package Assignment3;

import java.util.Scanner;

public class OfficeEntry {

	public static void main(String[] args) {
		 
		Scanner read=new Scanner(System.in);
		
		System.out.println("Enter your Arrival Time :- ");
		int time=read.nextInt();
		
		if(time<=9) {
			System.out.println("ALLOWED");
		}
		else {
			System.out.println("LATE ENTRY");
		}
		read.close();
	}

}
