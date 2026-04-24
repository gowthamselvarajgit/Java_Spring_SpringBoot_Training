package org.gowtham;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
//        StringBuffer stringBuffer = new StringBuffer(str);
//        System.out.println(stringBuffer.reverse());

        int start = 0;
        int end = str.length()-1;

        char[] characterArray = new char[str.length()];
        while (start != str.length()){
            characterArray[start] = str.charAt(end);
            end--;
            start++;
        }
        System.out.println(new String(characterArray));
    }
}
