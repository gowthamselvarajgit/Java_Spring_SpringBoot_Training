package org.gowtham;

import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        StringBuffer sb = new StringBuffer(str);
        String reversedStr = sb.reverse().toString();
        System.out.println(reversedStr);
    }
}
