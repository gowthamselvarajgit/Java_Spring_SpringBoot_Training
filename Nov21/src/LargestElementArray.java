package src;

import java.util.Scanner;

public class LargestElementArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arraySize = sc.nextInt();
		int[] array = new int[arraySize];
		for (int index = 0; index < arraySize; index += 1) {
			array[index] = sc.nextInt();
		}
		
		int largest = 0;
		for(int index = 0; index < arraySize; index += 1) {
			if(array[index] > largest) {
				largest = array[index];
			}
		}
		System.out.println("Largest Number : " + largest);
	}
}
