package Assignment3;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		System.out.print("Enter the Consumed Units :- ");
		int unit=read.nextInt();
		
		if(unit<=100) {
			int num=unit*5;
			System.out.println(num);
		}
		else if(unit>100&&unit<=200) {
			int num=unit*7;
			System.out.println(num);
		}
		else {
			int num=unit*10;
			System.out.println(num);
		}
		read.close();
	}

}
