package org.gowtham;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class SumNumberFromFile {
    public static void main(String[] args) {
        String filepath = "src/main/java/org/gowtham/content.txt";
        try(BufferedReader br = new BufferedReader(new FileReader(filepath))){
            String content;
            int sum = 0;
            while ((content = br.readLine()) != null){
                for (char ch : content.toCharArray()){
                    if(Character.isDigit(ch)){
                        sum = sum + ch - '0';
                    }
                }
            }
            System.out.println(sum);
        }
        catch (IOException message){
            System.out.println("File Not Found");
        }
    }
}
