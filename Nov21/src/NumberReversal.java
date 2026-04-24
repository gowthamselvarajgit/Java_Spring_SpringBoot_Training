package src;
import java.util.*;
public class NumberReversal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int reversal = 0;
		sc.close();
		while(number > 0) {
			int temp = number % 10;
			reversal = reversal * 10 + temp;
			number = number / 10;
		}
		System.out.println(reversal);
	}
}
