package org.gowtham;

import java.util.Scanner;

public class PrimeNumber{
    public boolean primeChecker(int number){
        if(number < 2){
            return false;
        }
        for(int i = 2; i * i <= number; i++){
            if(number % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        PrimeNumber object = new PrimeNumber();
        if(object.primeChecker(number)){
            System.out.println("It is Prime Number");
        }
        else{
        System.out.println("It is Not Prime Number");
    }
    }
}
