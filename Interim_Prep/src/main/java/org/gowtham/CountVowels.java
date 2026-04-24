package org.gowtham;

import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for (int index = 0; index < str.length(); index += 1){
            char ch = str.charAt(index);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                count += 1;
            }
        }
        System.out.println("Vowels Count: " + count);
    }
}
