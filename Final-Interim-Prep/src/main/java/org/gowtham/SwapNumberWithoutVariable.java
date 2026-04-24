package org.gowtham;

import java.util.Scanner;

public class SwapNumberWithoutVariable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();

        System.out.println("Number 1 : " + number1);
        System.out.println("Number 2 : " + number2);

        number1 = number1 + number2;
        number2 = number1 - number2;
        number1 = number1 - number2;

        System.out.println("Number 1 : " + number1);
        System.out.println("Number 2 : " + number2);


    }
}
