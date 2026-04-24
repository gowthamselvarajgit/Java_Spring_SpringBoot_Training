package org.gowtham;

import java.util.Scanner;

public class ReverseSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String[] stringArray = str.split(" ");
        System.out.println(stringArray[1] + " " + stringArray[0]);
    }
}
