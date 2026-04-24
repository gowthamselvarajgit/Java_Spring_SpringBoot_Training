package org.gowtham;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int[] array = new int[length];
        for (int index = 0; index < length; index += 1){
            array[index] = sc.nextInt();
        }

        Set<Integer> uniqueArray = new LinkedHashSet<>();
        for (int number : array){
            uniqueArray.add(number);
        }

        System.out.println(uniqueArray);
    }
}
