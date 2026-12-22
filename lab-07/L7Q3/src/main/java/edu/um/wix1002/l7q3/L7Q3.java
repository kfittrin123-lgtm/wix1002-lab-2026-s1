/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.um.wix1002.l7q3;

/**
 *
 * @author HP
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintWriter;

public class L7Q3 {
    
    static String reverse(String line){
        String result = "";
        for(int i = line.length() - 1; i >= 0;i--){
            result += line.charAt(i);
        }
        
        return result;
    }

    public static void main(String[] args) {
        String inputName = args.length > 0 ? args[0] : "course.txt";
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader("course.txt"));
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("reverse.txt"));
            String line;
            int count = 0;
            while((line = inputStream.readLine()) != null){
                outputStream.println(reverse(line));
                count++;
            }
            inputStream.close();
            outputStream.close();
            System.out.println(count + " line of " + inputName + " reversed into reverse.txt");
            
            
        }catch(IOException e){
            System.out.println("Problem with file found: " + e.getMessage());
        }
    }
}
