package src;
import java.util.Scanner;
public class SumOfArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arraySize = sc.nextInt();
		int[] array = new int[arraySize];
		for(int index = 0; index < arraySize; index += 1) {
			array[index] = sc.nextInt();
		}
		
		int sum = 0;
		for(int index = 0; index < arraySize; index += 1) {
			sum = sum + array[index];
		}
		System.out.println("Sum : " + sum);
	}
}
