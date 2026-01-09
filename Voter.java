package Assignment2;

import java.util.Scanner;

public class Voter {
	public static void main (String []args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Age");
		int age = sc.nextInt();
		if(age>=18) {
			System.out.println("ELIGIBLE");
		}
		else {
			System.out.println(" NOT ELIGIBLE");
			
		}
		sc.close();
	}

}
