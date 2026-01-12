package Assignment3;

import java.util.Scanner;

public class DayType {

	public static void main(String[] args) {
		
		Scanner read=new Scanner (System.in);
		
		System.out.print("Enter the Day number :- ");
		int day=read.nextInt();
		
		switch(day) {
		case 1:
			System.out.println("WORKING DAY");
			break;
		case 2:
			System.out.println("WORKING DAY");
			break;
		case 3:
			System.out.println("WORKING DAY");
			break;
		case 4:
			System.out.println("WORKING DAY");
			break;
		case 5:
			System.out.println("WORKING DAY");
			break;
		case 6:
			System.out.println("WEEKEND");
			break;
		case 7:
			System.out.println("WEEKEND");
			break;
		default:
			System.out.println("INVALID NUMBER");
		}
		read.close();

	}

}
