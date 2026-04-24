package org.gowtham;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SortedListStream {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> list = new ArrayList<>();
        for (int index = 0; index < size; index += 1){
            list.add(sc.nextInt());
        }
        List<Integer> sortedList = list.stream().sorted().toList();
        System.out.println(sortedList);

    }
}
