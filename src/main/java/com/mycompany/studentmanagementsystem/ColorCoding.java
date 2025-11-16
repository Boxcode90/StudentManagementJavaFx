/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import static com.mycompany.studentmanagementsystem.SortingByCategory.model2;
import static com.mycompany.studentmanagementsystem.Student.table;
import static com.mycompany.studentmanagementsystem.Student.model;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author Rafiq
 */

public class ColorCoding {
  static int [] ColorValues ={0xFCE7C8,0xB1C29E,0xFADA7A,0xF0A04B,0xFD8A8A,0xF0A8D0,0xCB9DF0,
0xFF87CA,0xEF9C66,0x92C7CF};  
  static String [] Values ={"1st Year","2nd Year","3rd Year","4th Year","BE","Btech",
"Computer Science", "Electrical Engineering", "Mechanical Engineering", "Civil Engineering"};
  public static int getColor(String CellValue){
    int index=0;
    for(int i=0;i<10;i++){
        if(CellValue.equals(Values[i])){
      index = i;
    }
    }   
return ColorValues[index];
}
public static void paintColor2(){
    TableCellRenderer renderer = new DefaultTableCellRenderer() {
         
            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                
          if(column==0){
               c.setBackground(new Color(0xE76F51));
           }
           else if(column==1){
               c.setBackground(new Color(0x36BA98)); 
           } 
           else{
            String Cell = (String) model2.getValueAt(row,column);          
            int Colour =ColorCoding.getColor(Cell);
            c.setBackground(new Color(Colour));
            c.setForeground(Color.black);          
           }
             return c;
            }
        };
    
        
     for (int j = 0; j < table.getColumnCount(); j++) {
            table.getColumnModel().getColumn(j).setCellRenderer(renderer);
        }
    
     table.repaint();
     table.revalidate();
   
    
}
public static void paintColor1(){
    TableCellRenderer renderer = new DefaultTableCellRenderer() {
         
            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                
           if(column==0){
               c.setBackground(new Color(0xE76F51));
           }
           else if(column==1){
               c.setBackground(new Color(0x36BA98)); 
           } 
           else{
            String Cell = (String) model.getValueAt(row,column);          
            int Colour =ColorCoding.getColor(Cell);
            c.setBackground(new Color(Colour));
            c.setForeground(Color.black);          
           }
             return c;
            }
        };
    
        
     for (int j = 0; j < table.getColumnCount(); j++) {
            table.getColumnModel().getColumn(j).setCellRenderer(renderer);
        }
    
     table.repaint();
     table.revalidate();
    
    
}
}
