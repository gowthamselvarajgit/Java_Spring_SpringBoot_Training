package org.gowtham;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Scanner;

public class RemoveDuplicateFromString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Set<Character> uniqueCharacter = new LinkedHashSet<>();
        for(char ch : str.toCharArray()){
            if(ch != ' ') {
                uniqueCharacter.add(ch);
            }
        }
        StringBuffer changedStr = new StringBuffer();
        for (char ch : uniqueCharacter){
            changedStr.append(ch);
        }
        System.out.println(changedStr);
    }
}
