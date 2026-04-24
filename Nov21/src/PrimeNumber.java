package src;
import java.util.*;
public class PrimeNumber {
	public static boolean prime_checker(int number) {
		if(number < 2) {
			return false;
		}
		int i = 2;
		while(i * i <= number) {
			if(number % i == 0) {
				return false;
			}
			i++;
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		sc.close();
		if(prime_checker(number)) {
			System.out.println("Prime Number");
		}
		else {
			System.out.println("Not a Prime Number");
		}
	}

}
