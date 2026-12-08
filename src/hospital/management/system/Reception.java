
package hospital.management.system;

// Importing Swing components for GUI development
import javax.swing.*;

// Importing AWT classes for colors, fonts and images
import java.awt.*;

// Importing event handling classes
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    // Constructor of Reception class
    Reception() {

        // Creating the main panel for the reception screen
        JPanel panel = new JPanel();
        panel.setLayout(null); // Using absolute positioning
        panel.setBounds(5, 160, 1525, 670);
        panel.setBackground(new Color(109, 164, 170));
        add(panel); // Adding panel to JFrame

        // Creating the top panel to hold buttons and images
        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5, 5, 1525, 150);
        panel1.setBackground(new Color(109, 164, 170));
        add(panel1);

        // Loading doctor image from the icon folder
        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("icon/dr.png"));

        // Resizing doctor image to 250 x 250 pixels
        Image image = i1.getImage().getScaledInstance(
                250, 250, Image.SCALE_DEFAULT);

        ImageIcon i2 = new ImageIcon(image);

        // Creating JLabel to display doctor image
        JLabel label = new JLabel(i2);
        label.setBounds(1300, 0, 250, 250);
        panel1.add(label);

        // Loading ambulance image from the icon folder
        ImageIcon i11 = new ImageIcon(
                ClassLoader.getSystemResource("icon/amb.png"));

        // Resizing ambulance image to 300 x 100 pixels
        Image image1 = i11.getImage().getScaledInstance(
                300, 100, Image.SCALE_DEFAULT);

        ImageIcon i22 = new ImageIcon(image1);

        // Creating JLabel to display ambulance image
        JLabel label1 = new JLabel(i22);
        label1.setBounds(1000, 50, 300, 100);
        panel1.add(label1);

        // Button 1: Add New Patient
        JButton btn1 = new JButton("Add New Patient");
        btn1.setBounds(30, 15, 200, 30);
        btn1.setBackground(new Color(246, 215, 118));
        panel1.add(btn1);

        // Opening NEW_PATIENT window when clicked
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new NEW_PATIENT();
            }
        });

        // Button 2: Room
        JButton btn2 = new JButton("Room");
        btn2.setBounds(30, 58, 200, 30);
        btn2.setBackground(new Color(246, 215, 118));
        panel1.add(btn2);

        // Opening Room window when clicked
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Room();
            }
        });

        // Button 3: Department
        JButton btn3 = new JButton("Department");
        btn3.setBounds(30, 100, 200, 30);
        btn3.setBackground(new Color(246, 215, 118));
        panel1.add(btn3);

        // Action performed when Department button is clicked
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Department functionality can be added here
                new Department();
            }
        });

        // Button 4: All Employee Information
        JButton btn4 = new JButton("All Employee Info");
        btn4.setBounds(270, 15, 200, 30);
        btn4.setBackground(new Color(246, 215, 118));
        panel1.add(btn4);

        // Action performed when All Employee Info is clicked
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Employee information functionality can be added here
                new Employee_info();
            }
        });

        // Button 5: Patient Information
        JButton btn5 = new JButton("Patient Info");
        btn5.setBounds(270, 58, 200, 30);
        btn5.setBackground(new Color(246, 215, 118));
        panel1.add(btn5);

        // Action performed when Patient Info is clicked
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Patient information functionality can be added here
                new ALL_Patient_info();
            }
        });

        // Button 6: Patient Discharge
        JButton btn6 = new JButton("Patient Discharge");
        btn6.setBounds(270, 100, 200, 30);
        btn6.setBackground(new Color(246, 215, 118));
        panel1.add(btn6);

        // Action performed when Patient Discharge is clicked
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Patient discharge functionality can be added here
                new patient_discharge();
            }
        });

        // Button 7: Update Patient Details
        JButton btn7 = new JButton("Update Patient Detail");
        btn7.setBounds(510, 15, 200, 30);
        btn7.setBackground(new Color(246, 215, 118));
        panel1.add(btn7);

        // Action performed when Update Patient Detail is clicked
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Update patient functionality can be added here
                new update_patient_details();
            }
        });

        // Button 8: Hospital Ambulance
        JButton btn8 = new JButton("Hospital Ambulance");
        btn8.setBounds(510, 58, 200, 30);
        btn8.setBackground(new Color(246, 215, 118));
        panel1.add(btn8);

        // Action performed when Hospital Ambulance is clicked
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Ambulance functionality can be added here
                new Ambulance();
            }
        });

        // Button 9: Search Room
        JButton btn9 = new JButton("Search Room");
        btn9.setBounds(510, 100, 200, 30);
        btn9.setBackground(new Color(246, 215, 118));
        panel1.add(btn9);

        // Action performed when Search Room is clicked
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Room search functionality can be added here
                new SearchRoom();
            }
        });

        // Button 10: Logout
        JButton btn10 = new JButton("Logout");
        btn10.setBounds(750, 15, 200, 30);
        btn10.setBackground(new Color(246, 215, 118));
        panel1.add(btn10);

        // Action performed when Logout is clicked
        btn10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Logout functionality can be added here
                setVisible(false);
                new Login();
            }
        });

        // Setting the dimensions of the Reception window
        setSize(1950, 1090);

        // Setting the background color of JFrame to white
        getContentPane().setBackground(Color.WHITE);

        // Using null layout for absolute positioning
        setLayout(null);

        // Making the Reception window visible
        setVisible(true);
    }

    // Main method: execution starts from here
    public static void main(String[] args) {

        // Creating an object of Reception class
        new Reception();
    }
}
