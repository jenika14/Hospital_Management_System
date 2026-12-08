
package hospital.management.system;

// Import Swing components like JFrame, JLabel, JButton, JOptionPane
import javax.swing.*;

// Import AWT classes for Font, Color and Image
import java.awt.*;

// Import event handling classes for button clicks
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Import ResultSet to store the result returned by SQL query
import java.sql.ResultSet;

// Login class extends JFrame to create a GUI window
// Implements ActionListener to handle button click events
public class Login extends JFrame implements ActionListener {

    // Declare variables for username, password and buttons
    JTextField textField;
    JPasswordField jPasswordField;
    JButton b1, b2;

    // Constructor: automatically executes when Login object is created
    Login() {

        // Create Username label
        JLabel namelabel = new JLabel("Username");
        namelabel.setBounds(40, 20, 100, 30); // Set position and size
        namelabel.setFont(new Font("Tahoma", Font.BOLD, 16)); // Set font
        namelabel.setForeground(Color.BLACK); // Set text color
        add(namelabel); // Add label to JFrame

        // Create Password label
        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        password.setFont(new Font("Tahoma", Font.BOLD, 16));
        password.setForeground(Color.BLACK);
        add(password);

        // Create username input field
        textField = new JTextField();
        textField.setBounds(150, 20, 150, 30);
        textField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        textField.setBackground(new Color(255, 179, 0));
        add(textField);

        // Create password input field
        // JPasswordField hides the entered password characters
        jPasswordField = new JPasswordField();
        jPasswordField.setBounds(150, 70, 150, 30);
        jPasswordField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        jPasswordField.setBackground(new Color(255, 179, 0));
        add(jPasswordField);

        // Load login image from the icon folder
        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/login.png"));

        // Resize the image to 500 x 500 pixels
        Image i1 = imageIcon.getImage().getScaledInstance(
                500, 500, Image.SCALE_DEFAULT);

        // Convert resized image into ImageIcon
        ImageIcon imageIcon1 = new ImageIcon(i1);

        // Display image using JLabel
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(320, -30, 400, 300);
        add(label);

        // Create Login button
        b1 = new JButton("Login");
        b1.setBounds(40, 140, 120, 30);
        b1.setFont(new Font("serif", Font.BOLD, 15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);

        // Register ActionListener to detect Login button click
        b1.addActionListener(this);
        add(b1);

        // Create Cancel button
        b2 = new JButton("Cancel");
        b2.setBounds(180, 140, 120, 30);
        b2.setFont(new Font("serif", Font.BOLD, 15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);

        // Register ActionListener to detect Cancel button click
        b2.addActionListener(this);
        add(b2);

        // Set background color of the window
        getContentPane().setBackground(new Color(109, 164, 170));

        // Set window dimensions
        setSize(750, 300);

        // Set window position on screen
        setLocation(400, 270);

        // Set layout to null for manual positioning
        setLayout(null);

        // Close application when window is closed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make window visible
        setVisible(true);
    }

    // This method executes whenever a registered button is clicked
    @Override
    public void actionPerformed(ActionEvent e) {

        // Check whether Login button was clicked
        if (e.getSource() == b1) {

            try {
                // Create connection object to connect Java with MySQL
                conn c = new conn();

                // Get username entered by the user
                String user = textField.getText();

                // Get password entered by the user
                String Pass = new String(jPasswordField.getPassword());

                // SQL query to check username and password in login table
                String q = "select * from login where ID='" + user +
                        "' and PW='" + Pass + "'";

                // Execute SQL query and store result
                ResultSet resultSet = c.statement.executeQuery(q);

                // Check whether matching username and password exist
                if (resultSet.next()) {

                    // Open Test window if login is successful
                    new Reception();

                    // Hide Login window
                    setVisible(false);

                } else {

                    // Display error message for invalid credentials
                    JOptionPane.showMessageDialog(null, "Invalid");
                }

            } catch (Exception E) {

                // Print error details if database operation fails
                E.printStackTrace();
            }

        } else {

            // Exit application when Cancel button is clicked
            System.exit(10);
        }
    }

    // Main method: execution starts from here
    public static void main(String[] args) {

        // Create Login class object and open login window
        new Login();
    }
}
