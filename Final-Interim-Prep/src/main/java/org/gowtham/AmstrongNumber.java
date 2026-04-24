package org.gowtham;

import java.util.Scanner;

public class AmstrongNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int duplicateNumber = number;

        double digitCount = 0;
        while (number!=0){
            digitCount += 1;
            number = number / 10;
        }

        number = duplicateNumber;
        double amsNumber = 0;
        while (number != 0){
            double digit = number % 10;
            amsNumber = amsNumber + Math.pow(digit,digitCount);
            number = number / 10;
        }

        if(amsNumber == duplicateNumber){
            System.out.println("Amstrong Number");
        }
        else{
            System.out.println("Not an Amstrong Number");
        }
    }
}
