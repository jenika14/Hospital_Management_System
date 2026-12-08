
package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department() {

        // Creating a panel to hold all components
        JPanel panel = new JPanel();

        // Setting panel position and size
        panel.setBounds(5, 5, 690, 490);

        // Removing default layout to set component positions manually
        panel.setLayout(null);

        // Setting background color of panel
        panel.setBackground(new Color(90, 156, 163));

        // Adding panel to the frame
        add(panel);

        // Creating JTable to display department records
        JTable table = new JTable();

        // Setting position and size of table
        table.setBounds(0, 40, 700, 350);

        // Setting table background color
        table.setBackground(new Color(90, 156, 163));

        // Setting font style and size of table
        table.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Adding table to panel
        panel.add(table);

        // Fetching department details from database
        try {
            // Creating database connection
            conn c = new conn();

            // SQL query to retrieve all records from department table
            String q = "select * from department";

            // Executing SQL query and storing result
            ResultSet resultSet = c.statement.executeQuery(q);

            // Displaying database records in JTable
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {

            // Printing error details if database operation fails
            e.printStackTrace();
        }

        // Creating label for Department column
        JLabel label1 = new JLabel("Department");

        // Setting position and size of label
        label1.setBounds(101, 11, 105, 20);

        // Setting font style and size
        label1.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Adding label to panel
        panel.add(label1);

        // Creating label for Phone Number column
        JLabel label2 = new JLabel("Phone number");

        // Setting position and size of label
        label2.setBounds(340, 11, 150, 20);

        // Setting font style and size
        label2.setFont(new Font("Tahoma", Font.BOLD, 14));

        // Adding label to panel
        panel.add(label2);

        // Creating BACK button
        JButton b1 = new JButton("BACK");

        // Setting position and size of button
        b1.setBounds(400, 410, 130, 30);

        // Setting button background color
        b1.setBackground(Color.black);

        // Setting button text color
        b1.setForeground(Color.white);

        // Adding button to panel
        panel.add(b1);

        // Adding action listener to handle BACK button click
        b1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                // Hiding the current Department window
                setVisible(false);
            }
        });

        // Removing title bar and window borders
        setUndecorated(true);

        // Setting frame size
        setSize(700, 500);

        // Setting frame layout to null
        setLayout(null);

        // Setting frame position on screen
        setLocation(350, 250);

        // Making the frame visible
        setVisible(true);
    }

    // Main method: execution starts from here
    public static void main(String[] args) {

        // Creating an object of Department class
        new Department();
    }
}
