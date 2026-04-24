package org.gowtham;

import java.util.Scanner;

public class SecondLargestNumberArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] array = new int[size];
        for (int index = 0; index < size; index += 1){
            array[index] = sc.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;

        for (int index = 0; index < size; index += 1){
            if(array[index] > largest){
                second_largest = largest;
                largest = array[index];
            }
            else if(array[index] > second_largest && array[index] < largest){
                second_largest = array[index];
            }
        }
        System.out.println("Second Largest : " + second_largest);
    }
}
