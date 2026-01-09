package Assignment2;

import java.util.Scanner;

public class Bonus {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Ammount");
		int salary = sc.nextInt();
		
		System.out.println("Enter Experience");
		int experience = sc.nextInt();
		if(salary>=30000 && experience >= 3) {
			System.out.println("Bonus Eligible");
	}
		else {
			System.out.println("Not Eligible");
		}

}
}
