package Assignment2;

import java.util.Scanner;

public class Loan {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Age");
		int age = sc.nextInt();
		
		System.out.println("Enter your Salary");
		double salary = sc.nextDouble();
		
		System.out.println("Enter your score");
		int score = sc.nextInt();
		
//		if(age >= 21 && salary >= 25000 && score >= 700) {
//			System.out.println("Loan is Approval");
//		}
//		else {
//			System.out.println("Loan is Rejected");
//			
//		}
		if(age>=21) {
			if(salary>=25000) {
				if(score>=700) {
					System.out.println("LOAN APPROVED");
				}
				else {
					System.out.println("Rejected");
				}
			}
			else {
				System.out.println("Rejected");
			}
		}
		else {
			System.out.println("Rejected");
		}
		sc.close();
	}

}
