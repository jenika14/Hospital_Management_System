
package hospital.management.system;

// Importing Swing components for GUI development
import javax.swing.*;

// Importing AWT classes for colors, fonts and images
import java.awt.*;

// Importing event handling classes
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Importing JDBC ResultSet to retrieve database records
import java.sql.ResultSet;

// Importing Date class to get the current date and time
import java.util.Date;

public class NEW_PATIENT extends JFrame implements ActionListener {

    // Declaring GUI components as instance variables
    JComboBox comboBox; // Dropdown for selecting ID proof
    JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposite;
    JRadioButton r1, r2; // Radio buttons for gender selection
    Choice c1; // Dropdown for selecting available room
    JLabel date; // Label to display current date and time
    JButton b1, b2; // ADD and Back buttons

    // Constructor of NEW_PATIENT class
    NEW_PATIENT() {

        // Creating the main panel for the patient form
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        // Loading patient image from the icon folder
        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/patient.png"));

        // Resizing the patient image to 200 x 200 pixels
        Image image = imageIcon.getImage().getScaledInstance(
                200, 200, Image.SCALE_DEFAULT);

        ImageIcon imageIcon1 = new ImageIcon(image);

        // Creating JLabel to display the patient image
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        // Creating heading for the patient registration form
        JLabel labelName = new JLabel("NEW PATIENT FORM");
        labelName.setBounds(118, 11, 260, 53);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelName);

        // Creating label for ID proof selection
        JLabel labelID = new JLabel("ID:");
        labelID.setBounds(35, 76, 200, 14);
        labelID.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelID.setForeground(Color.white);
        panel.add(labelID);

        // Creating dropdown menu for selecting ID proof type
        comboBox = new JComboBox(
                new String[]{"Aadhar Card", "Voter Id", "Driving License"});
        comboBox.setBounds(271, 73, 150, 20);
        comboBox.setBackground(new Color(3, 45, 48));
        comboBox.setForeground(Color.white);
        comboBox.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(comboBox);

        // Creating label for ID proof number
        JLabel labelNumber = new JLabel("Number:");
        labelNumber.setBounds(35, 111, 200, 14);
        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelNumber.setForeground(Color.white);
        panel.add(labelNumber);

        // Text field to enter ID proof number
        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271, 111, 150, 20);
        panel.add(textFieldNumber);

        // Creating label for patient name
        JLabel labelName1 = new JLabel("Name:");
        labelName1.setBounds(35, 151, 200, 14);
        labelName1.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelName1.setForeground(Color.white);
        panel.add(labelName1);

        // Text field to enter patient name
        textName = new JTextField();
        textName.setBounds(271, 151, 150, 20);
        panel.add(textName);

        // Creating label for gender selection
        JLabel labelGender = new JLabel("Gender:");
        labelGender.setBounds(35, 191, 200, 14);
        labelGender.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelGender.setForeground(Color.white);
        panel.add(labelGender);

        // Creating Male radio button
        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Tahoma", Font.BOLD, 14));
        r1.setForeground(Color.white);
        r1.setBackground(new Color(109, 164, 170));
        r1.setBounds(271, 191, 80, 15);
        panel.add(r1);

        // Creating Female radio button
        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Tahoma", Font.BOLD, 14));
        r2.setForeground(Color.white);
        r2.setBackground(new Color(109, 164, 170));
        r2.setBounds(350, 191, 80, 15);
        panel.add(r2);

        // Creating label for disease information
        JLabel labelDisease = new JLabel("Disease:");
        labelDisease.setBounds(35, 231, 200, 14);
        labelDisease.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDisease.setForeground(Color.white);
        panel.add(labelDisease);

        // Text field to enter patient's disease
        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(271, 231, 150, 20);
        panel.add(textFieldDisease);

        // Creating label for room selection
        JLabel labelRoom = new JLabel("Room:");
        labelRoom.setBounds(35, 274, 200, 14);
        labelRoom.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelRoom.setForeground(Color.white);
        panel.add(labelRoom);

        // Creating Choice dropdown to display room numbers
        c1 = new Choice();

        try {

            // Establishing database connection
            conn c = new conn();

            // Fetching all room records from the Room table
            ResultSet resultSet = c.statement.executeQuery(
                    "select * from Room");

            // Adding each room number to the Choice dropdown
            while (resultSet.next()) {
                c1.add(resultSet.getString("room_no"));
            }

        } catch (Exception e) {

            // Displaying database errors
            e.printStackTrace();
        }

        // Setting properties of room dropdown
        c1.setBounds(271, 274, 150, 20);
        c1.setFont(new Font("Tahoma", Font.BOLD, 14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3, 45, 48));
        panel.add(c1);

        // Creating label for current date and time
        JLabel labelDate = new JLabel("Time:");
        labelDate.setBounds(35, 316, 200, 14);
        labelDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDate.setForeground(Color.white);
        panel.add(labelDate);

        // Getting the current system date and time
        Date date1 = new Date();

        // Displaying current date and time using JLabel
        date = new JLabel("" + date1);
        date.setBounds(271, 316, 250, 14);
        date.setForeground(Color.white);
        date.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(date);

        // Creating label for deposit amount
        JLabel labelDeposite = new JLabel("Deposite:");
        labelDeposite.setBounds(35, 359, 200, 17);
        labelDeposite.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDeposite.setForeground(Color.white);
        panel.add(labelDeposite);

        // Text field to enter deposit amount
        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(271, 359, 150, 20);
        panel.add(textFieldDeposite);

        // Creating ADD button to register a new patient
        b1 = new JButton("ADD");
        b1.setBounds(100, 430, 120, 30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.black);

        // Registering ActionListener for ADD button
        b1.addActionListener(this);
        panel.add(b1);

        // Creating Back button to close the patient form
        b2 = new JButton("Back");
        b2.setBounds(260, 430, 120, 30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.black);

        // Registering ActionListener for Back button
        b2.addActionListener(this);
        panel.add(b2);

        // Removing default JFrame title bar and borders
        setUndecorated(true);

        // Setting JFrame dimensions
        setSize(850, 550);

        // Using null layout for absolute positioning
        setLayout(null);

        // Setting window position on the screen
        setLocation(300, 250);

        // Making the patient form visible
        setVisible(true);
    }

    // Handling button click events
    @Override
    public void actionPerformed(ActionEvent e) {

        // Checking whether ADD button was clicked
        if (e.getSource() == b1) {

            // Establishing database connection
            conn c = new conn();

            // Variable to store selected gender
            String radioBTN = null;

            // Checking which gender radio button is selected
            if (r1.isSelected()) {
                radioBTN = "Male";
            } else if (r2.isSelected()) {
                radioBTN = "Female";
            }

            // Getting selected ID proof type from JComboBox
            String s1 = (String) comboBox.getSelectedItem();

            // Getting ID proof number from text field
            String s2 = textFieldNumber.getText();

            // Getting patient name
            String s3 = textName.getText();

            // Storing selected gender
            String s4 = radioBTN;

            // Getting disease information
            String s5 = textFieldDisease.getText();

            // Getting selected room number
            String s6 = c1.getSelectedItem();

            // Getting current date and time
            String s7 = date.getText();

            // Getting deposit amount
            String s8 = textFieldDeposite.getText();

            try {

                // SQL query to insert patient details into Patient_Info table
                String q = "insert into Patient_Info values('" + s1 + "','"
                        + s2 + "','" + s3 + "','" + s4 + "','" + s5
                        + "','" + s6 + "','" + s7 + "','" + s8 + "')";

                // SQL query to update room availability to Occupied
                String q1 = "update room set Availability = 'Occupied' where room_no=" + s6;

                // Executing INSERT query to save patient information
                c.statement.executeUpdate(q);

                // Executing UPDATE query to change room availability
                c.statement.executeUpdate(q1);

                // Displaying success message after insertion
                JOptionPane.showMessageDialog(null, "Added Successfully");

                // Closing the patient form after successful registration
                setVisible(false);

            } catch (Exception E) {

                // Displaying database or SQL errors
                E.printStackTrace();
            }

        } else {

            // Closing the form when Back button is clicked
            setVisible(false);
        }
    }

    // Main method: program execution starts here
    public static void main(String[] args) {

        // Creating an object of NEW_PATIENT class
        new NEW_PATIENT();
    }
}
