package org.gowtham;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DuplicateInStringArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        String[] stringArray = new String[length];
        for (int index = 0; index < length; index += 1){
            stringArray[index] = sc.next();
        }

        Set<String> uniqueSet = new HashSet<>();
        Set<String> duplicateSet = new HashSet<>();
        for (String str : stringArray){
            if(!uniqueSet.add(str)){
                duplicateSet.add(str);
            }
        }
    }
}
