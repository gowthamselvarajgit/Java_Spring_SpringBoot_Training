package src;

import java.util.Scanner;

public class SimpleInterest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Principal Amount: ");
		int principal_amount = sc.nextInt();
		System.out.println("Enter the Rate of Interest: ");
		double rate_of_interest = sc.nextDouble();
		System.out.println("Enter the Number of Years: ");
		double years = sc.nextDouble();
		
		double simple_interest = (principal_amount * rate_of_interest * years) / 100;
		System.out.printf("Simple Interest: %.2f " , simple_interest ); 
	}
}
