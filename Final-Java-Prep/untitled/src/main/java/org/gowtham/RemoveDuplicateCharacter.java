package org.gowtham;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicateCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Set<Character> charSet = new LinkedHashSet<>();

        for (int index = 0; index < str.length(); index += 1){
            charSet.add(str.charAt(index));
        }

        StringBuffer stringBuffer = new StringBuffer();
        for (Character ch : charSet){
            stringBuffer.append(ch);
        }

        System.out.println(stringBuffer.toString());
    }
}
