/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmanagementsystem;

/**
 *
 * @author Rafiq
 */
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.Border;
import java.awt.event.*;
public class Student {
public static javax.swing.JTable table;
public static DefaultTableModel model;
public static JScrollPane pan;
public static int i=0;
public static JPanel mainP;
public static int total=0;
public static JLabel Total;
 public static void main(String args[]){
    String [] Years = {"All Year","1st Year","2nd Year","3rd Year","4th Year"};
    String [] Courses = {"All Course","BE","Btech"};
    String [] Depts = {"All Dept","Computer Science", "Electrical Engineering", "Mechanical Engineering", "Civil Engineering"};
    JFrame frame = new JFrame("FlowLayout Example");
         frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                SaveToFile.clearFile("C:\\Users\\Rafiq\\Documents\\NetBeansProjects\\StudentManagementSystem\\StudentData.txt");
                SaveToFile.Save();
            }
        });
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLayout(null);
        mainP = new JPanel();
        mainP.setBounds(0,0,700,700);
        mainP.setBackground(Color.LIGHT_GRAY);
        mainP.setLayout(new BoxLayout(mainP,BoxLayout.Y_AXIS));
        frame.add(mainP);
        JButton addnew = new JButton("Add Student");
        addnew.setBackground(Color.WHITE);
        addnew.setForeground(Color.BLACK);
        JTextField SearchText = new JTextField("Enter Name");
        JButton search = new JButton("Search");
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        search.setBorder(border);
        search.setOpaque(true);
        Total = new JLabel("Total:"+total);
        Total.setBorder(border);
        Total.setForeground(Color.white);
        Total.setBackground(Color.black);
        Total.setOpaque(true);
        JComboBox Year = new JComboBox(Years);
        JComboBox Course = new JComboBox(Courses);
        JComboBox Dept = new JComboBox(Depts);
        Year.setSelectedIndex(0);
        Course.setSelectedIndex(0);
        Dept.setSelectedIndex(0);
        Dept.setPreferredSize(new Dimension(70,25));
        SearchText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (SearchText.getText().equals("Enter Name")) {
                    SearchText.setText(""); // Clear placeholder text
                    SearchText.setForeground(Color.BLACK); // Set normal text color
                }
            }
        
            @Override
            public void focusLost(FocusEvent e) {
                if (SearchText.getText().isEmpty()) {
                    SearchText.setText("Enter Name"); 
                    SearchText.setForeground(Color.GRAY);
                }
                
            }
            
        });
        
        search.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
                    String Name = SearchText.getText();
                    Search.search(Name);              
        }
     
    }); 
        JPanel Buttons = new JPanel();
        Buttons.setLayout(new FlowLayout(FlowLayout.LEFT));
        Buttons.setMaximumSize(new Dimension(700,50));
        Buttons.setBackground(Color.green);
        Buttons.add(addnew);
        Buttons.add(SearchText);
        Buttons.add(search);
        Buttons.add(Total);
        Buttons.add(Year);
        Buttons.add(Course);
        Buttons.add(Dept); 
        JButton reset = new JButton("Reset");
        Buttons.add(reset);
        mainP.add(Buttons);
        String[] columnNames = {"Name", "DOB", "Year", "Course", "Department"};
        model = new DefaultTableModel(new Object[][]{}, columnNames);
        table = new JTable(model);
        
      
  pan = new JScrollPane();
  pan.setViewportView(table);
  mainP.add(pan);
       addnew.addActionListener(new ActionListener() {
    @Override
            public void actionPerformed(ActionEvent e) {        
                addNew.addNew();
            }
        });       
     frame.setVisible(true);     
     LoadFromFile.Load();
     Year.addActionListener(new ActionListener(){
     public void actionPerformed(ActionEvent e){
           String year = (String)Year.getSelectedItem();
           String course =(String)Course.getSelectedItem();
           String dept= (String) Dept.getSelectedItem();
          SortingByCategory.sortByCategory(year, course, dept);
     }
     }
     );
     Course.addActionListener(new ActionListener(){
     public void actionPerformed(ActionEvent e){
           String year = (String)Year.getSelectedItem();
           String course =(String)Course.getSelectedItem();
           String dept= (String) Dept.getSelectedItem();
          SortingByCategory.sortByCategory(year, course, dept);
     }
     }
     );
     Dept.addActionListener(new ActionListener(){
     public void actionPerformed(ActionEvent e){
           String year = (String)Year.getSelectedItem();
           String course =(String)Course.getSelectedItem();
           String dept= (String) Dept.getSelectedItem();
          SortingByCategory.sortByCategory(year, course, dept);
     }
     }
     );
    reset.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent e){
        Year.setSelectedIndex(0);
        Course.setSelectedIndex(0);
        Dept.setSelectedIndex(0);
        Student.newEntry("ZZZ"," ","1st Year","BE","Computer Science");
        int n= model.getRowCount();
        model.removeRow(n-1);
        table.repaint();
        ColorCoding.paintColor1();
        total--;
        Total.setText("Total:"+total);
    }
    });
    table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (row >= 0) { 
                   System.out.println(model.getRowCount());
                   DisplayDetails.Display((DefaultTableModel)table.getModel(),row);
                }
            }
        });
   
    //Cell Coloring
    ColorCoding.paintColor1();
    
 }
public static void newEntry(String Name,String DOB,String Year,String Course,String Dept){
  Student.table.setModel(model);
  model.addRow(new Object[]{Name,DOB,Year,Course,Dept});
  total++;
  Sorting.BubbleSort(Name);
  Total.setText("Total:"+total);
 }
}



