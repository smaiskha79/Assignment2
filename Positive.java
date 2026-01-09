package Assignment2;

import java.util.Scanner;

public class Positive {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in );
		
		System.out.println("Enter number");
		int num = sc.nextInt();
		
		if(num > 0) {
			System.out.println("Number is Positive");
		}
		 else if (num < 0){
			System.out.println("Number is Negative");
		}
		 else if (num == 0){
				System.out.println("Number is Zero");
	}
		 else {
			
					System.out.println("");
		 }
		sc.close();

}
}
