package org.gowtham;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicateString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        Set<Character> uniqueCharacters = new LinkedHashSet<>();
        for(int index = 0; index < str.length(); index += 1){
            uniqueCharacters.add(str.charAt(index));
        }
        StringBuffer changedStr = new StringBuffer();
        for (char ch : uniqueCharacters){
            changedStr.append(ch);
        }
        System.out.println(changedStr);
    }
}
