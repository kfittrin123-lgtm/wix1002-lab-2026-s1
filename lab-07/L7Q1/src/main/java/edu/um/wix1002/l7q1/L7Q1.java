/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.um.wix1002.l7q1;

/**
 *
 * @author HP
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;
import java.io.IOException;
public class L7Q1 {

    public static void main(String[] args) {
        String[] codes = {"WXES1116","WXES1115","WXES1110","WXES1112"};
        String[] courseNames = {"Programming I","Data Structure","Operating System","Computing Mathematics I"};
        
        try{
            ObjectOutputStream write = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for(int i = 0;i<codes.length;i++){
                write.writeUTF(codes[i]);
                write.writeUTF(courseNames[i]);
            }
            write.close();
            
        }catch(IOException e){
            System.out.println("Problem with file found");
            return;
        }
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the course codes: ");
        String wanted = input.nextLine().trim();
        
        String found = null;
        
        try{
            ObjectInputStream read = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try{
                while(found == null){
                    String code = read.readUTF();
                    String name = read.readUTF();
                    if(code.equalsIgnoreCase(wanted)){
                        found = name;
                    }
                }
                
            }catch(IOException e){
                System.out.println("Probelm with file found");
            }
            
            read.close();
            
        }catch(IOException e){
            System.out.println("Problem with file found");
        }
        
        if(found != null)
            System.out.println("Course : " + found);
        else{
            System.out.println("no course with code " + wanted + " in coursename.dat");
        }
        
    }
}
