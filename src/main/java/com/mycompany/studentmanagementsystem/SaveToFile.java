/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

/**
 *
 * @author Rafiq
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import static com.mycompany.studentmanagementsystem.Student.model;
public class SaveToFile {
    public static void clearFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(""); 
            System.out.println("File cleared successfully.");
        } catch (IOException e) {
            System.out.println("Error clearing the file.");
            e.printStackTrace();
        }
    }

    public static void Save(){
        int n=model.getRowCount();
        File file = new File("C:\\Users\\Rafiq\\Documents\\NetBeansProjects\\StudentManagementSystem\\StudentData.txt");
        try{
            file.createNewFile();
        }
        catch(IOException e){
            System.out.println("Error occurred while file access");
        }
        
         try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            for(int i=0;i<n;i++){
                String Name =(String)model.getValueAt(i, 0);
                if(!Name.equals("ZZZ")){
               writer.write((String)model.getValueAt(i,0)+","+(String)model.getValueAt(i,1)+","
 +(String)model.getValueAt(i,2)+","+(String)model.getValueAt(i,3)+","+(String)model.getValueAt(i,4));
               writer.newLine();
            }
            }
            System.out.println("Save Successful");
        } catch (IOException e) {
            System.out.println("Error while reading or writing to the file.");
            e.printStackTrace();
        }
    }
    }

