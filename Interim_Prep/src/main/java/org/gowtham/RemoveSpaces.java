package org.gowtham;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        List<Character> noSpaceList = new ArrayList<>();
        StringBuilder br = new StringBuilder();

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i) != ' '){
                br.append(str.charAt(i));
            }
        }

//        for(int index = 0; index < str.length(); index += 1){
//            if(str.charAt(index) != ' '){
//                noSpaceList.add(str.charAt(index));
//            }
//        }
//        StringBuffer newStr = new StringBuffer();
//        for (char ch : noSpaceList){
//            newStr.append(ch);
//        }
//        System.out.println(newStr);
        System.out.println(br);
    }
}
