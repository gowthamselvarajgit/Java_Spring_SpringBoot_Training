package org.gowtham;

import java.util.*;

public class InterviewIdiot {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 4, 5, 5, 5};
        Map<Integer, Integer> duplicateFrequency = new HashMap<>();
        for(int index = 0; index < array.length; index += 1){
            if(duplicateFrequency.containsKey(array[index])){
                duplicateFrequency.put(array[index], duplicateFrequency.get(array[index])+1);
            }
            else{
                duplicateFrequency.put(array[index], 1);
            }
        }
        for (Map.Entry<Integer, Integer> entry : duplicateFrequency.entrySet()) {
            if(entry.getValue() > 1){
                System.out.println("Duplicate element: " + entry.getKey());
            }
        }
    }
}
