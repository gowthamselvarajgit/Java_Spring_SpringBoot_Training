package src;
import java.util.*;
public class FibonacciSeries {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int first = 0; 
		int second = 1;
		int sum = 1;
		System.out.print(first + " " + second);
		for(int i = 2; i < number; i++) {
			int next = first + second;
			System.out.print(" " + next);
			sum = sum + next;
			first = second;
			second = next;
		}
		System.out.println();
		System.out.println("Sum : " + sum);
	}
}
