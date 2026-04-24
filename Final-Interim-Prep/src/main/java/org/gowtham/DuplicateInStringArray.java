package org.gowtham;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DuplicateInStringArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        String[] array = new String[length];
        for (int index = 0; index < length; index += 1){
            array[index] = sc.next();
        }
        List<String> uniqueList = new ArrayList<>();
        List<String> duplicateList = new ArrayList<>();

        for(String str : array){
            if(uniqueList.contains(str)){
                duplicateList.add(str);
            }else {
                uniqueList.add(str);
            }
        }
        System.out.println(duplicateList);
    }
}
