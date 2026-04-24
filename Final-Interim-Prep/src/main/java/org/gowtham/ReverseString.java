package org.gowtham;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuffer strbr = new StringBuffer(str);
        System.out.println(strbr.reverse());
    }
}
