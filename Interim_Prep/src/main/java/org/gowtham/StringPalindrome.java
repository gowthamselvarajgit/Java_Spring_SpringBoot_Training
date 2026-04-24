package org.gowtham;

import java.util.Scanner;

public class StringPalindrome {
    public boolean checkPalindrome(String str){
        int start = 0;
        int end = str.length()-1;
        while (start < end){
            if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        StringPalindrome obj = new StringPalindrome();
        if(obj.checkPalindrome(str)){
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not Palindrome");
        }
    }
}
