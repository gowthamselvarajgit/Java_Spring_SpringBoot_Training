package org.gowtham;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();
        int first = 0;
        int second = 1;
        System.out.print(first + ", ");
        System.out.print(second + ", ");
        for (int i = 3; i <= range; i++){
            int next = first + second;
            first = second;
            second = next;
            System.out.print(next + ", ");
        }
    }
}
