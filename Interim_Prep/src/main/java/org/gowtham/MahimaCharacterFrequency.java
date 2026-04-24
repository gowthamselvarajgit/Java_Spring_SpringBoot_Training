package org.gowtham;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MahimaCharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char ch = sc.nextLine().charAt(0);
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for(int index = 0; index < str.length(); index += 1){
            if(frequencyMap.containsKey(str.charAt(index))){
                frequencyMap.put(str.charAt(index), frequencyMap.get(str.charAt(index))+1);
            }
            else {
                frequencyMap.put(str.charAt(index), 1);
            }
        }
        if(frequencyMap.containsKey(ch)){
            System.out.println(frequencyMap.get(ch));
        }
        else {
            System.out.println("Character Not found");
        }
    }
}
