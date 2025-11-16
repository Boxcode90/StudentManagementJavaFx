/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

/**
 *
 * @author Rafiq
 */
import static com.mycompany.studentmanagementsystem.Student.model;
public class Sorting {
    public static void BubbleSort(String SortName){
   int n = model.getRowCount(); 
   if(n>1){
   for(int i=n-1;i>0;i--){
       String EntryName = (String)model.getValueAt(i-1, 0);
       if(SortName.compareToIgnoreCase(EntryName)>0){
          break;
       }
       else{
           model.moveRow(i,i,i-1);
       }
       
   }
    }
}
}
