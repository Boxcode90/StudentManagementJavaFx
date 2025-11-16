/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

/**
 *
 * @author Rafiq
 */

import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class Edit{
   static  String [] Years = {"1st Year","2nd Year","3rd Year","4th Year"};
   static String [] Courses = {"BE","Btech"};
   static String [] Depts = { "Computer Science", "Electrical Engineering", "Mechanical Engineering", "Civil Engineering"};
    public static void editEntry(DefaultTableModel model,int i){
         JFrame frame3 = new JFrame();
       frame3.setLayout(new GridLayout(0,2,10,10));
      frame3.setSize(500,200);
       
        
        JTextField Name = new JTextField((String)model.getValueAt(i, 0));
        JTextField DOB = new JTextField((String)model.getValueAt(i, 1));
        JComboBox Year = new JComboBox(Years);
        Year.setSelectedItem(model.getValueAt(i, 2));
        JComboBox Course = new JComboBox(Courses);
        Course.setSelectedItem(model.getValueAt(i, 3));
        JComboBox Dept = new JComboBox(Depts);
        Dept.setSelectedItem(model.getValueAt(i, 4));
       
         JButton Save = new JButton("Save");
         JButton Close = new JButton("Close");
          frame3.add(new JLabel("Name:"));
          frame3.add(Name);
        frame3.add(new JLabel("DOB:"));
         frame3.add(DOB);
        frame3.add(new JLabel("Year:"));
         frame3.add(Year);
        frame3.add(new JLabel("Course"));
         frame3.add(Course);
        frame3.add(new JLabel("Dept"));
         frame3.add(Dept);
         frame3.add(Save);
         frame3.add(Close);
    frame3.setVisible(true);
        Save.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
      model.removeRow(i);
      Student.newEntry(Name.getText(),DOB.getText(),(String)Year.getSelectedItem(),(String)Course.getSelectedItem(),(String)Dept.getSelectedItem());
        JOptionPane.showMessageDialog(null,"Successfully Saved!!!","Entry Save Status",JOptionPane.INFORMATION_MESSAGE);
        Sorting.BubbleSort(Name.getText());
        frame3.dispose();
        }
        });

         Close.addActionListener(new ActionListener() {
    @Override
            public void actionPerformed(ActionEvent e) {
         frame3.dispose();
            }
        });
    }
}

