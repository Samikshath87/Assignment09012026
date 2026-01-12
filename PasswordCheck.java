package Assignment3;

import java.util.Scanner;

public class PasswordCheck {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		System.out.println("Enter the Password :- ");
		String pword=read.next();
		
		if(pword.length()>=8) {
			System.out.println("STRONG PASSWORD");
		}
		else {
			System.out.println("WEAK PASSWORD");
		}
        read.close();
	}

}
