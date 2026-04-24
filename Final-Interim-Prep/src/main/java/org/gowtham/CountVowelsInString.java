package org.gowtham;

import java.util.Scanner;

public class CountVowelsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int countVowels = 0;
        int countConsonants = 0;
        for(char ch : str.toCharArray()){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                countVowels += 1;
            }
            else {
                if(ch != ' ') {
                    countConsonants += 1;
                }
            }
        }
        System.out.println("Vowels Count : " + countVowels);
        System.out.println("Consonants Count : " + countConsonants);
    }
}
