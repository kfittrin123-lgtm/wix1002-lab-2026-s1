/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.um.wix1002.l7q4;

/**
 *
 * @author HP
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class L7Q4 {

    public static void main(String[] args) {
        String inputName = args.length > 0 ? args[0] : "course.txt";
        int characters = 0;
        int words = 0;
        int lines = 0;
        
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader(inputName));
            String line;
            while((line = inputStream.readLine()) != null){
                lines++;
                characters += line.length();
                if(!line.isEmpty()){
                    words += line.split(" ").length;
                }
            }
            
            inputStream.close();
            
        }catch(IOException e){
            System.out.println("Problem with file found: " + e.getMessage());
        }
        System.out.println("File: " + inputName);
        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Lines: " + lines);
        
    }
}
