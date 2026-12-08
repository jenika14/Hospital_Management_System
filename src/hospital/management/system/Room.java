
package hospital.management.system;

// Importing DbUtils to convert ResultSet into JTable model
import net.proteanit.sql.DbUtils;

// Importing Swing components for GUI
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Importing JDBC ResultSet to retrieve database records
import java.sql.ResultSet;

public class Room extends JFrame {

    Room() {

        // Creating a table to display room details
        JTable table;

        // Creating a panel to hold all GUI components
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        // Loading room image from the icon folder
        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/roomm.png"));

        // Resizing the image to 200 x 200 pixels
        Image image = imageIcon.getImage().getScaledInstance(
                200, 200, Image.SCALE_DEFAULT);

        ImageIcon imageIcon1 = new ImageIcon(image);

        // Creating a label to display the image
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600, 200, 200, 200);
        panel.add(label);

        // Creating JTable to display room information
        table = new JTable();
        table.setBounds(10, 40, 500, 400);
        table.setBackground(new Color(90, 156, 163));
        panel.add(table);

        // Fetching room details from the database
        try {

            // Establishing database connection
            conn c = new conn();

            // SQL query to retrieve all records from Room table
            String q = "select * from room";

            // Executing SQL query and storing result
            ResultSet resultSet = c.statement.executeQuery(q);

            // Converting database ResultSet into JTable model
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {

            // Displaying database error details
            e.printStackTrace();
        }

        // Creating label for Room Number column
        JLabel label1 = new JLabel("Room No");
        label1.setBounds(12, 15, 80, 15);
        label1.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label1);

        // Creating label for Availability column
        JLabel label2 = new JLabel("Availability");
        label2.setBounds(127, 15, 80, 15);
        label2.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label2);

        // Creating label for Price column
        JLabel label3 = new JLabel("Price");
        label3.setBounds(250, 15, 80, 15);
        label3.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label3);

        // Creating label for Bed Type column
        JLabel label4 = new JLabel("Bed Type");
        label4.setBounds(380, 15, 80, 15);
        label4.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label4);

        // Creating Back button
        JButton back = new JButton("Back");
        back.setBounds(200, 500, 120, 30);

        // Setting button colors
        back.setBackground(Color.BLACK);
        back.setBackground(Color.white);

        panel.add(back);

        // Adding action listener to Back button
        back.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                // Closing the current Room window
                setVisible(false);
            }
        });

        // Removes the default JFrame title bar, minimize, maximize and close buttons
        setUndecorated(true);

        // Setting JFrame dimensions
        setSize(900, 600);

        // Using null layout for absolute positioning
        setLayout(null);

        // Setting window position on the screen
        setLocation(300, 230);

        // Making the Room window visible
        setVisible(true);
    }

    // Main method: program execution starts here
    public static void main(String[] args) {

        // Creating an object of Room class
        new Room();
    }
}
