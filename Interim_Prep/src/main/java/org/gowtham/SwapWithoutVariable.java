package org.gowtham;

import java.util.Scanner;

public class SwapWithoutVariable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();

        System.out.println("Before Number 1: " + number1);
        System.out.println("Before Number 2: " + number2);

        number1 = number1 + number2;
        number2 = number1 - number2;
        number1 = number1 - number2;

        System.out.println("After Number 1: " + number1);
        System.out.println("After Number 2: " + number2);
    }
}
