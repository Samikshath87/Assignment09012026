package Assignment3;

import java.util.Scanner;

public class FirstNaturalNumber {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		System.out.print("Enter the Number :- ");
		int num=read.nextInt();
		
		for(int i=1;i<=num;i++) {
			System.out.print(i + " ");
		}
		read.close();

	}

}
