package org.gowtham;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int reversedNumber = 0;
         while(number != 0){
             int temp = number % 10;
             reversedNumber = reversedNumber * 10 + temp;
             number = number / 10;
         }
        System.out.println(reversedNumber);
    }
}
