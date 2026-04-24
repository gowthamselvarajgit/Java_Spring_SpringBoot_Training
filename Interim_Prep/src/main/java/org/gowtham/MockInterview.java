package org.gowtham;

import java.util.HashMap;
import java.util.Map;

//int[] array = {1,2,3,4,1,2,3,4,2,2,4,4,4,9,19,25}
public class MockInterview {
    public static void main(String[] args){
        int[] array = {1,2,3,4,1,2,3,4,2,2,4,4,4,9,19,25};
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int index = 0; index < array.length; index += 1){
            if(frequencyMap.containsKey(array[index])){
                frequencyMap.put(array[index], frequencyMap.get(array[index])+1);
            }
            else{
                frequencyMap.put(array[index], 1);
            }
        }
        for(Map.Entry<Integer, Integer> mapping : frequencyMap.entrySet()){
            System.out.println(mapping);
        }
    }
}
