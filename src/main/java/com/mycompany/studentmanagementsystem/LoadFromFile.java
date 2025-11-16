/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author Rafiq
 */
public class LoadFromFile {
    public static void Load(){
        
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\Rafiq\\Documents\\NetBeansProjects\\StudentManagementSystem\\StudentData.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] StudentDetails = line.split(",");
                if (StudentDetails.length == 5) {
                    String Name = StudentDetails[0];
                    String DOB=StudentDetails[1];
                    String Year=StudentDetails[2];
                    String Course=StudentDetails[3];
                    String Dept =StudentDetails[4];
                    Student.newEntry(Name, DOB, Year, Course, Dept);                   
                }
            }
            System.out.println("Existing contacts loaded from file.");
        } catch (IOException e) {
            System.out.println("An error occurred while reading from the file.");
            e.printStackTrace();
        }
    }
    }

