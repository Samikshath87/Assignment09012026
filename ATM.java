package Assignment3;

import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
		Scanner read=new Scanner(System.in);

		System.out.print("Enter the Account Balance :- ");
		int amount=read.nextInt();
		
		System.out.print("Enter the Withdrawal Amount :- ");
		int wd=read.nextInt();
		
		if(amount%100 ==0) {
			if(amount>=wd) {
				System.out.println("WITHDRAWAL SUCCESSFUL");
			}
			else {
				System.out.println("INSUFFICIENT BALANCE");
			}
		}
		else {
			System.out.println("INVALID AMOUNT");
		}
		read.close();
	}

}
