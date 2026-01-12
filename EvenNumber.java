package Assignment3;

import java.util.Scanner;

public class EvenNumber {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		System.out.print("Enter a Number :- ");
		int num=read.nextInt();
       
		for(int i=1;i<=num;i++) {
			if(i%2==0) {
				System.out.print(i+ " ");
			}
		}
		read.close();
	}

}
