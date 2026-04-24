package org.gowtham;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrequencyNumberArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int[] array = new int[length];
        for(int index = 0; index < length; index += 1){
            array[index] = sc.nextInt();
        }

        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int index = 0; index < length; index += 1){
            if(frequencyMap.containsKey(array[index])){
                frequencyMap.put(array[index], frequencyMap.get(array[index]) + 1);
            }
            else{
                frequencyMap.put(array[index], 1);
            }
        }
        System.out.println(frequencyMap);
    }
}
