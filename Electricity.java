package Assignment2;

import java.util.Scanner;

public class Electricity {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Check unit consumed");
		int unit = sc.nextInt();
		
		if(unit <= 100) {
			System.out.println("LOW USAGE");
		}
		else if(101<=unit && unit <= 300) {
			System.out.println("MEDIUM USAGE");
		}
		else {
			System.out.println("HIGH USAGE");
		}
		sc.close();

	}

}
