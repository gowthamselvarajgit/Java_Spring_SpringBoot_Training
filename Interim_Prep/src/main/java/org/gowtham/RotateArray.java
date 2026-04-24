package org.gowtham;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arraySize = sc.nextInt();
        int[] array = new int[arraySize];
        for (int index = 0; index < arraySize; index += 1){
            array[index] = sc.nextInt();
        }

        int start = 0;
        int end = arraySize-1;
        while (start < end){
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start += 1;
            end -= 1;
        }
        System.out.println(Arrays.toString(array));
    }
}
