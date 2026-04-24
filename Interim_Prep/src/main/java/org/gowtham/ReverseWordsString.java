package org.gowtham;

import java.util.Scanner;

public class ReverseWordsString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String[] word = str.split(" ");
        for (int index  = word.length-1; index >= 0; index--){
            System.out.print(word[index] + " ");
        }
    }
}
