
package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info() {

        // Creating a panel to hold all GUI components
        JPanel panel = new JPanel();

        // Setting panel position and dimensions
        panel.setBounds(5, 5, 990, 590);

        // Setting panel background color
        panel.setBackground(new Color(109, 164, 170));

        // Using null layout to set component positions manually
        panel.setLayout(null);

        // Adding panel to the frame
        add(panel);

        // Creating JTable to display employee information
        JTable table = new JTable();

        // Setting position and size of JTable
        table.setBounds(10, 34, 948, 450);

        // Setting table background color
        table.setBackground(new Color(109, 164, 170));

        // Setting font style and size of table
        table.setFont(new Font("Tahoma", Font.BOLD, 12));

        // Adding JTable to panel
        panel.add(table);

        // Fetching employee records from the database
        try {

            // Establishing database connection
            conn c = new conn();

            // SQL query to retrieve all records from EMP_INFO table
            String q = "select * from EMP_INFO";

            // Executing SQL query and storing the result
            ResultSet resultSet = c.statement.executeQuery(q);

            // Displaying database records inside JTable
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {

            // Printing error details if database operation fails
            e.printStackTrace();
        }

        // Creating label for employee Name column
        JLabel label1 = new JLabel("Name");

        // Setting label position and size
        label1.setBounds(31, 9, 150, 20);

        // Setting label font
        label1.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Adding label to panel
        panel.add(label1);

        // Creating label for employee Age column
        JLabel label2 = new JLabel("Age");

        label2.setBounds(170, 9, 150, 20);
        label2.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label2);

        // Creating label for employee Phone Number column
        JLabel label3 = new JLabel("Phone Number");

        label3.setBounds(324, 9, 150, 20);
        label3.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label3);

        // Creating label for employee Salary column
        JLabel label4 = new JLabel("Salary");

        label4.setBounds(490, 9, 150, 20);
        label4.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label4);

        // Creating label for employee Gmail column
        JLabel label5 = new JLabel("Gmail");

        label5.setBounds(640, 9, 150, 20);
        label5.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label5);

        // Creating label for employee Aadhar Number column
        JLabel label6 = new JLabel("Aadhar Number");

        label6.setBounds(810, 9, 150, 20);
        label6.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label6);

        // Creating BACK button to close the current window
        JButton button = new JButton("BACK");

        // Setting button position and size
        button.setBounds(350, 500, 120, 30);

        // Setting button background color
        button.setBackground(Color.BLACK);

        // Setting button text color
        button.setForeground(Color.white);

        // Adding button to panel
        panel.add(button);

        // Adding ActionListener to handle BACK button click
        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                // Hiding the current Employee_info window
                setVisible(false);
            }
        });

        // Removing title bar and window borders
        setUndecorated(true);

        // Setting frame width and height
        setSize(1000, 600);

        // Setting frame position on screen
        setLocation(350, 230);

        // Setting frame layout to null
        setLayout(null);

        // Making the Employee_info window visible
        setVisible(true);
    }

    // Main method: execution starts from here
    public static void main(String[] args) {

        // Creating object of Employee_info class
        new Employee_info();
    }
}
