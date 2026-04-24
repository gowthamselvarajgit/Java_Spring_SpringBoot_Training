package org.gowtham;

import java.util.HashMap;
import java.util.Map;

public class AskedNumberFrequency {
    public static void main(String[] args){
        int[] array = {1,2,3,2,4,1,3,5,2,1,3,3};
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int index = 0; index < array.length; index++){
            if(frequencyMap.containsValue(array[index])){
                frequencyMap.put(array[index], frequencyMap.get(array[index])+1);
            }
            else {
                frequencyMap.put(array[index], 1);
            }
        }
        System.out.println(frequencyMap);

    }
}
