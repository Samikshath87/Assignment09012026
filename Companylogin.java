package Assignment3;

import java.util.Scanner;

public class Companylogin {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		int pass=1234;
		for(int i=0;i<3;i++) {
		System.out.print("Enter The Password :- ");
		int pw=read.nextInt();
		if(pw==pass) {
			System.out.println("LOGIN SUCCESSFUL");
			return;
		}
		else {
			System.out.println("TRY AGAIN!");
		}
		}
		System.out.println("ACCOUNT LOCKED");
		
		read.close();
	}

}
