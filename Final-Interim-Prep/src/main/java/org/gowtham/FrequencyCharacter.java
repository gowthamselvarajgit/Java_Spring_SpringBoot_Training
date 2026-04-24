package org.gowtham;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
public class FrequencyCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (int index  = 0; index < str.length(); index += 1){
            if(frequencyMap.containsKey(str.charAt(index))){
                frequencyMap.put(str.charAt(index), frequencyMap.get(str.charAt(index))+1);
            }
            else {
                frequencyMap.put(str.charAt(index), 1);
            }
        }
        for(Map.Entry<Character, Integer> frequency : frequencyMap.entrySet()){
            System.out.print(frequency + " ");
        }

    }
}
