package org.gowtham;
import java.util.*;

public class StringPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuffer strBr = new StringBuffer(str);
        String reversedStr = strBr.reverse().toString();

        if(str.equals(reversedStr)){
            System.out.println("It is a Palindrome");
        }
        else{
            System.out.println("It is not a Palindrome");
        }
    }
}
