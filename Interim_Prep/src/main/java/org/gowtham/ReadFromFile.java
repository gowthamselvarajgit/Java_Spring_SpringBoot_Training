package org.gowtham;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFromFile {
    public static void main(String[] args) {
        String filename = "C:\\Users\\2460502\\OneDrive - Cognizant\\Desktop\\Java_Training\\Interim_Prep\\src\\main\\java\\org\\gowtham\\content.txt";
//        String filename = "./content.txt";


        int sum = 0;
        try(BufferedReader obj = new BufferedReader(new FileReader(filename))){
            String content;
            while((content = obj.readLine()) != null){
                for(int i = 0; i < content.length(); i++){
                    char ch = content.charAt(i);
                    sum = sum + ch - '0';
                }
            }
            System.out.println(sum);
        }catch (IOException e){
            System.out.println("File Not Found");
        }
    }
}
