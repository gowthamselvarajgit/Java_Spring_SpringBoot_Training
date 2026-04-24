package org.gowtham;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class DuplicateStringArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arraySize = sc.nextInt();
        String[] array = new String[arraySize];
        for (int index = 0; index < arraySize; index += 1){
            array[index] = sc.next();
        }

        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();

        for (String str : array) {
            if (!seen.add(str)){
                duplicates.add(str);
            }
        }

        System.out.println(duplicates);
    }
}
