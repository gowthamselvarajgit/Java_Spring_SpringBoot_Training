package org.gowtham;

import java.util.Scanner;

public class FactorialNumber {
    public int findFactorial(int num){
        int fact = 1;
        for(int i = 1; i <= num; i++){
            fact = fact * i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        FactorialNumber obj = new FactorialNumber();
        int result = obj.findFactorial(num);
        System.out.println(result);
    }
}
