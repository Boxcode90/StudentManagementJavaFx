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
import static com.mycompany.studentmanagementsystem.Student.table;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseListener;
import static com.mycompany.studentmanagementsystem.Student.Total;
public class SortingByCategory {
    public static int total2;
    static int n=model.getRowCount();
    static String[] columnNames = {"Name", "DOB", "Year", "Course", "Department"};
    static DefaultTableModel model2= new DefaultTableModel(new Object[][]{}, columnNames); 
     public static void sortByCategory(String Year,String Course,String Dept){ 
       total2=0;
      model2.setRowCount(0);
         if(Year.equals("All Year") && Course.equals("All Course") && Dept.equals("All Dept")){
      Student.table.setModel(model);
     }   
          else if(Year.equals("All Year") && Course.equals("All Course")){
         for(int i=0;i<n;i++){
              if(model.getValueAt(i,4).equals(Dept)){
                  SortingByCategory.addEntry(i);
              }
          }
          } 
         else if(Year.equals("All Year") && Dept.equals("All Dept")){
         for(int i=0;i<n;i++){
              if(model.getValueAt(i,3).equals(Course)){
                  SortingByCategory.addEntry(i);
              }
          }
          } 
         else if(Dept.equals("All Dept") && Course.equals("All Course")){
         for(int i=0;i<n;i++){
              if(model.getValueAt(i,2).equals(Year)){
                  SortingByCategory.addEntry(i);
              }
          }
          } 
         else if(Year.equals("All Year")){
          for(int i=0;i<n;i++){
              if(model.getValueAt(i,3).equals(Course) && model.getValueAt(i, 4).equals(Dept)){
                  SortingByCategory.addEntry(i);
              }
          }
         }
         else if(Course.equals("All Course")){
            for(int i=0;i<n;i++){
              if(model.getValueAt(i,2).equals(Year) && model.getValueAt(i, 4).equals(Dept)){
                  SortingByCategory.addEntry(i);
              }
          } 
         } 
          else if(Dept.equals("All Dept")){
            for(int i=0;i<n;i++){
              if(model.getValueAt(i,2).equals(Year) && model.getValueAt(i, 3).equals(Course)){
                  SortingByCategory.addEntry(i);
              }
          } 
          }
          else{
           for(int i=0;i<n;i++){
              if(model.getValueAt(i,2).equals(Year) && model.getValueAt(i, 3).equals(Course)&& model.getValueAt(i,4).equals(Dept)){
                  SortingByCategory.addEntry(i);
              }
          }              
          }

   for (MouseListener listener : table.getMouseListeners()) {
    table.removeMouseListener(listener);
   }
          if(!(Year.equals("All Year") && Course.equals("All Course") && Dept.equals("All Dept"))){
      table.setModel(model2);
          }
        table.revalidate();
        table.repaint();
    table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (row >= 0) {
                    DisplayDetails.Display((DefaultTableModel)table.getModel(),row);
                }
                  
            }
        });
    ColorCoding.paintColor2();
          }
     
public static void addEntry(int r){
    String Name = (String)model.getValueAt(r, 0);
    String DOB=  (String)model.getValueAt(r, 1);
    String Year =(String)model.getValueAt(r, 2);
    String Course = (String) model.getValueAt(r, 3);
    String Dept = (String)model.getValueAt(r, 4);          
    model2.addRow(new Object[]{Name,DOB,Year,Course,Dept});
    total2++;
    Total.setText("Total:"+total2);
    
}     
}
