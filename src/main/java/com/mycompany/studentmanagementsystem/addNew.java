/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import static com.mycompany.studentmanagementsystem.Student.newEntry;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 *
 * @author Rafiq
 */
public class addNew {
    static String selectedDOB;
    public static void addNew(){ 
    String [] Years = {"1st Year","2nd Year","3rd Year","4th Year"};
    String [] Courses = {"BE","Btech"};
    String [] Depts = { "Computer Science", "Electrical Engineering", "Mechanical Engineering", "Civil Engineering"};
    JFrame frame2 = new JFrame();
    JPanel main2 = new JPanel();
    main2.setLayout(new GridLayout(0,2,10,10));
    frame2.add(main2);
    frame2.setSize(500,200);
    main2.add(new JLabel("NAME:"));
    JTextField Name = new JTextField();
    main2.add(Name);
    main2.add(new JLabel("Date of Birth:"));
    com.toedter.calendar.JDateChooser DOB = new com.toedter.calendar.JDateChooser();
    DOB.setDateFormatString("dd/MM/yyyy");
    DOB.getDateEditor().addPropertyChangeListener("date", evt -> {
                Date selectedDate = DOB.getDate();
                if (selectedDate != null) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Format date
                    selectedDOB = sdf.format(selectedDate);
                }
            });
    main2.add(DOB);
    main2.add(new JLabel("Year:"));
    JComboBox Year = new JComboBox(Years);
    main2.add(Year);
    main2.add(new JLabel("COurse:"));
    JComboBox Course = new JComboBox(Courses);
    main2.add(Course);
    main2.add(new JLabel("Department:"));
    JComboBox Dept = new JComboBox(Depts);
    main2.add(Dept);
    
    JButton Save = new JButton("Save");
    JButton Close= new JButton("Close");
    main2.add(Save);
    main2.add(Close);
    
    Close.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            frame2.dispose();
        }
        
    });
    Save.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            String name = Name.getText();
            String dob= selectedDOB;
            String year = (String) Year.getSelectedItem();
            String course = (String) Course.getSelectedItem();
            String dept = (String) Dept.getSelectedItem();
            newEntry(name,dob,year,course,dept);
            JOptionPane.showMessageDialog(null,"Successfully Saved!!!","Entry Save Status",JOptionPane.INFORMATION_MESSAGE);
            frame2.dispose();
        }
     
    });
    frame2.setVisible(true);
    }
}
