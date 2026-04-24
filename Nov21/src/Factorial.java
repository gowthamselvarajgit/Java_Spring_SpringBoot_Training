package src;
import java.util.*;
public class Factorial {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		sc.close();
		long factorial = 1;
		for(int i = 2; i <= number; i++) {
			factorial = factorial * i;
		}
		System.out.println("Factorial of a Number " + number + " is : " + factorial );
	}
}
