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
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import static com.mycompany.studentmanagementsystem.Student.total;
import static com.mycompany.studentmanagementsystem.Student.Total;
public class DisplayDetails {
    static JFrame frame3;
    public static void Display(DefaultTableModel model,int i){
    frame3 = new JFrame();
    JPanel main3 = new JPanel();
    frame3.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    main3.setLayout(new GridLayout(0,2,10,10));
    frame3.add(main3);
    frame3.setSize(400,300);
    main3.add(new JLabel("Name:"));
    JLabel Name = new JLabel((String) model.getValueAt(i, 0));  
    main3.add(Name);
    main3.add(new JLabel("Date of Birth:"));
   JLabel DOB = new JLabel((String) model.getValueAt(i,1));
    main3.add(DOB);
    main3.add(new JLabel("Year:"));
    JLabel Year = new JLabel((String) model.getValueAt(i,2));
    main3.add(Year);
    main3.add(new JLabel("Course:"));
    JLabel Course = new JLabel((String) model.getValueAt(i,3));
    main3.add(Course);
    main3.add(new JLabel("Department:"));
    JLabel Dept = new JLabel((String) model.getValueAt(i,4));
    main3.add(Dept);
    JButton Editbutton = new JButton("Edit");
    JButton Delete = new JButton("Delete");
    main3.add(Editbutton);
    main3.add(Delete);
    
    Delete.addActionListener(new ActionListener() {
    @Override
            public void actionPerformed(ActionEvent e) {
   int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to proceed?", "Confirmation",
           JOptionPane.YES_NO_OPTION);
   if (response == JOptionPane.YES_OPTION) {
  model.removeRow(i);
  total--;
  Total.setText("Total:"+total);
} else if (response == JOptionPane.NO_OPTION) {
  //Do nothing 
}               
         frame3.dispose();
            }
        });
    Editbutton.addActionListener(new ActionListener() {
    @Override
            public void actionPerformed(ActionEvent e) { 
           Edit.editEntry(model,i);
           frame3.dispose();
            }
        });
    frame3.setVisible(true);
   

    }
}
  
     
    
    