import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
      String rollno;
      String name;
      String branch;
      Student(String rollno,String name,String branch) {
      this.rollno=rollno;
      this.name=name;
      this.branch=branch;
     }
     public String toString() {
              return "Roll No: " + rollno +
                      "\nName: " + name +
                      "\nBranch: " + branch;
      }
   }

public class StudentManagementSystem extends JFrame implements ActionListener {
     JButton addbtn,searchbtn,deletebtn,displaybtn;
     JLabel title;
     JPanel panel;
     ArrayList<Student> students = new ArrayList<>();
     StudentManagementSystem() {
     setTitle("Student Management System");
     setSize(500,400);
     setLayout(new BorderLayout());
     title = new JLabel("Student Management System",JLabel.CENTER);
     add(title,BorderLayout.NORTH);
     panel = new JPanel();
     panel.setLayout(new GridLayout(4,1,15,15));
     addbtn = new JButton("Add Student");
     searchbtn = new JButton("Search Student");
     deletebtn = new JButton("Delete Student");
     displaybtn = new JButton("Display All Students");
     panel.add(addbtn);
     panel.add(searchbtn);
     panel.add(deletebtn);
     panel.add(displaybtn);
     add(panel,BorderLayout.CENTER);
     addbtn.addActionListener(this);
     searchbtn.addActionListener(this);
     deletebtn.addActionListener(this);
     displaybtn.addActionListener(this);
     setDefaultCloseOperation(EXIT_ON_CLOSE);
     setVisible(true);
  }
public void actionPerformed(ActionEvent e) {
      if(e.getSource() == addbtn) {
         String roll = JOptionPane.showInputDialog("Enter Roll Number: ");
         String name = JOptionPane.showInputDialog("Enter Name: ");
         String branch = JOptionPane.showInputDialog("Enter Branch: ");
         Student s = new Student(roll,name,branch);
         students.add(s);
         JOptionPane.showMessageDialog(this,"Student Added Successfully");
      }
      else if(e.getSource() == searchbtn) {
            String roll = JOptionPane.showInputDialog("Enter Roll Number: ");
            boolean found = false;
            for(Student s: students) {
               if(s.rollno.equals(roll)) {
                  JOptionPane.showMessageDialog(this,s.toString());
                   found = true;
                    break;
                 }
            }
          if(!found) {
          JOptionPane.showMessageDialog(this,"Student Not Found");
          }
      }
     else if(e.getSource() == deletebtn) {
           String roll = JOptionPane.showInputDialog("Enter Roll Number: ");
           Student deletestudent = null;
           for(Student s: students) {
              if(s.rollno.equals(roll)) {
               deletestudent = s;
               break;
              } 
           }
        if(deletestudent != null) {
          students.remove(deletestudent);
          JOptionPane.showMessageDialog(this,"Student Deleted");
         }
        else {
            JOptionPane.showMessageDialog(this,"Student Not Found");
         }
      }
      else if(e.getSource() == displaybtn) {
       if(students.isEmpty()) {
         JOptionPane.showMessageDialog(this,"Student List is Empty");
          return;
        }
       StringBuilder data = new StringBuilder();
       for(Student s : students) {
         data.append(s.toString()).append("\n");
       }
       JTextArea area = new JTextArea(data.toString());
       JScrollPane pane = new JScrollPane(area);
       JOptionPane.showMessageDialog(this,pane,"Student Records",JOptionPane.INFORMATION_MESSAGE);
        }
 }
public static void main(String[] args) {
   new StudentManagementSystem();
}
}