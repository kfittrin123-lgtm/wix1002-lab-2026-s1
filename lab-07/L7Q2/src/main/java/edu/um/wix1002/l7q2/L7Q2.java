/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.um.wix1002.l7q2;

/**
 *
 * @author HP
 */
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class L7Q2 {

    public static void main(String[] args) {
        try{
            URL u = URI.create("https://fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(10000);
            cnn.setReadTimeout(10000);
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter print = new PrintWriter(new FileOutputStream("index.htm"));
            
            int lines = 0;
            while(in.hasNextLine()){
                print.println(in.nextLine());
                lines++;
            }
            
            in.close();
            print.close();
            System.out.println(lines + " lines has been writen in index.htm");
            
        }catch(IOException e){
            System.out.println("Something went wrong : " + e.getMessage());
        }
    }
}
