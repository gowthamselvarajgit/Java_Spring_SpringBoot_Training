package src;
import java.util.*;
public class DecimalToBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int decimal_number = sc.nextInt();
		sc.close();
		int orginal_number = decimal_number;
		String binary = "";
		
		while(decimal_number > 0) {
			int remainder = decimal_number % 2;
			binary = remainder + binary;
			decimal_number = decimal_number / 2;
		}
		
		System.out.println("Decimal Number : " + orginal_number);
		System.out.print("Binary Number : " + binary);
	}

}
