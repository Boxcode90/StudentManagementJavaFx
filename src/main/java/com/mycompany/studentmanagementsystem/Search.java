/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

/**
 *
 * @author Rafiq
 */
import static com.mycompany.studentmanagementsystem.SortingByCategory.model2;
import static com.mycompany.studentmanagementsystem.Student.model;
import static com.mycompany.studentmanagementsystem.Student.table;
public class Search  {
    public static void search(String SearchName){
     int n=model.getRowCount();
     model2.setNumRows(0);
     for(int i=0;i<n;i++){
         String Name =(String) model.getValueAt(i,0);
         if(Name.contains(SearchName)){
            SortingByCategory.addEntry(i);
         }
     }
     table.setModel(model2);
     ColorCoding.paintColor2();
}
}
