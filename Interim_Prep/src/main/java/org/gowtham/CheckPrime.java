package org.gowtham;

import java.util.Scanner;

public class CheckPrime {
    public boolean primeChecker(int number){
        if(number <= 1){
            return false;
        }
        if (number == 2 || number == 3) {
            return true;
        }
        for (int i=2; i*i <= number;i++ ){
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        CheckPrime obj = new CheckPrime();
        if(obj.primeChecker(number)){
            System.out.println("Prime Number");
        }
        else {
            System.out.println("Not a Prime Number");
        }
    }
}
