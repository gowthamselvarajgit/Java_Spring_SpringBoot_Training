package org.gowtham;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ReadNumberFromFile {
    public static void main(String[] args) {
        String filePath = "src/main/java/org/gowtham/numbers.txt";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))){
            String number = bufferedReader.readLine();
            int sum = 0;
            if (number != null){
                char[] charArray = number.toCharArray();

                for (char ch : charArray){
                    if (Character.isDigit(ch)){
                        sum = sum + Character.getNumericValue(ch);
                    }
                }
                System.out.println(sum);
            }
        }catch (Exception e){
            System.out.println("File not found");
        }
    }
}
