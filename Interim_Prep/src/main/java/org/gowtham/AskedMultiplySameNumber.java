package org.gowtham;

import java.util.Scanner;

public class AskedMultiplySameNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int product = 1;
        while (number != 0){
            int temp = number % 10;
            product = product * temp;
            number = number / 10;
        }
        System.out.println(product);
    }
}
