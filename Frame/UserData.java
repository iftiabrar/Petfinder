package Frame;
import Class.Conn;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.sql.*;

public class UserData extends JFrame {
    private JPanel panel, panel2;
    private JTable table;
    private DefaultTableModel model;
    private Font f1;
    private String[] column = { "User Name", "Password", "Email", "Phone" };
    private static DefaultTableModel staticModel; // Static reference to the table model

    public UserData() {
        super("PetFinder");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f1 = new Font("Segoe UI", Font.PLAIN, 12);
        Color c3 = new Color(196, 114, 204);
        Color c2 = new Color(207, 207, 207);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 75);
        panel.setBackground(c3);

        panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(0, 75, 800, 425);
        panel2.setBackground(Color.WHITE);

        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(column);
        table.setModel(model);
        table.setSelectionBackground(Color.decode("#8AC5FF"));
        table.setBackground(Color.WHITE);
        table.setFont(f1);
        table.setRowHeight(30);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(0).setPreferredWidth(170);
        table.getColumnModel().getColumn(1).setPreferredWidth(170);
        table.getColumnModel().getColumn(2).setPreferredWidth(170);
        table.getColumnModel().getColumn(3).setPreferredWidth(170);
        Border btb = BorderFactory.createLineBorder(Color.BLACK, 1);
        table.setBorder(btb);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(53, 96, 680, 300);
        panel2.add(scroll);
        table.setBackground(c2);

        staticModel = model; // Initialize the static model

        // Load data from the database
        loadDataFromDatabase();

        // Add log out button
        JButton b3 = new JButton("Log out");
        b3.setBackground(Color.WHITE);
        b3.setBounds(660, 20, 100, 30);
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Signin s1 = new Signin();
                s1.setVisible(true);
                setVisible(false);
            }
        });
        panel.add(b3);
		//Delete button
		JButton deleteButton = new JButton("Delete");
        deleteButton.setBackground(Color.WHITE);
        deleteButton.setBounds(550, 20, 100, 30); // Adjust position as needed
        deleteButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) 
	{
        // Get the selected row
        int selectedRow = table.getSelectedRow();
        
        if (selectedRow != -1) {
            // Get the username of the selected user
            String usernameToDelete = (String) table.getValueAt(selectedRow, 0); // Assuming the username is in the first column
            
            // Remove the selected row from the table
            staticModel.removeRow(selectedRow);
            
            // Call method to delete the user from the database
            deleteUserFromDatabase(usernameToDelete);
        } else {
            JOptionPane.showMessageDialog(null, "Please select a user to delete.");
        }
    }
	});
	
	// Add edit button
JButton editButton = new JButton("Edit");
editButton.setBackground(Color.WHITE);
editButton.setBounds(440, 20, 100, 30); // Adjust position as needed
editButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        // Get the selected row
        int selectedRow = table.getSelectedRow();

        if (selectedRow != -1) {
            // Get the data from the selected row
            String username = (String) table.getValueAt(selectedRow, 0); 
            String password = (String) table.getValueAt(selectedRow, 1);
            String email = (String) table.getValueAt(selectedRow, 2);
            String phone = (String) table.getValueAt(selectedRow, 3);

            // Show a dialog to confirm the changes or edit the data manually
            String newUsername = JOptionPane.showInputDialog("Edit Username:", username);
            String newPassword = JOptionPane.showInputDialog("Edit Password:", password);
            String newEmail = JOptionPane.showInputDialog("Edit Email:", email);
            String newPhone = JOptionPane.showInputDialog("Edit Phone:", phone);

            if (newUsername != null && newPassword != null && newEmail != null && newPhone != null) {
                // Check if the new username already exists in the database
                if (isUsernameAvailable(newUsername)) {
                    // Update the table
                    table.setValueAt(newUsername, selectedRow, 0); // Update the username
                    table.setValueAt(newPassword, selectedRow, 1); // Update the password
                    table.setValueAt(newEmail, selectedRow, 2);    // Update the email
                    table.setValueAt(newPhone, selectedRow, 3);    // Update the phone

                    // Call method to update the database
                    updateUserInDatabase(username, newUsername, newPassword, newEmail, newPhone);
                } else {
                    JOptionPane.showMessageDialog(null, "Username is already taken. Please choose another.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please select a user to edit.");
        }
    }
});
panel.add(editButton);





panel.add(deleteButton);           

        this.add(panel);
        this.add(panel2);
        this.setVisible(true);
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
    }
	
	
	
	    // Static method to add a new user to the table
        public static void addUserToTable(String[] userData) {
        staticModel.addRow(userData);
        }


    // Method to load data from the database
    private void loadDataFromDatabase() {
        String dbUrl = Conn.URL; 
        String dbUsername = Conn.USER; 
        String dbPassword = Conn.PASSWORD; 

        try {
            
            Connection connection = Conn.open();
			
			// Clear existing rows before adding fresh data
			 model.setRowCount(0);

            // SQL query to fetch user data
            String query = "SELECT username, password, email, phone FROM user_info"; 
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            // Loop through the ResultSet and add rows to the table model
            while (resultSet.next()) {
    String username = resultSet.getString("username");
    
    // Check if the username is already in the table
    boolean exists = false;
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 0).equals(username)) {
            exists = true;
            break;
        }
    }
    
    if (!exists) {
        String password = resultSet.getString("password");
        String email = resultSet.getString("email");
        String phone = resultSet.getString("phone");
        model.addRow(new Object[]{username, password, email, phone});
    }
}


            // Close resources
            resultSet.close();
            statement.close();
            connection.close();

        } 
		catch (SQLException e) 
		{
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading user data: " + e.getMessage());
        }
    }
	
	
	// Method to delete a user from the database
    private void deleteUserFromDatabase(String username) {
    String dbUrl = Conn.URL; 
    String dbUsername = Conn.USER; 
    String dbPassword = Conn.PASSWORD; 
    
    try {
        
        Connection connection = Conn.open();
        
        // SQL query to delete user by username
        String query = "DELETE FROM user_info WHERE username = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, username); // Set the username to be deleted
        
        // Execute the update
        int rowsAffected = preparedStatement.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "User deleted successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Error deleting user.");
        }
        
        // Close resources
        preparedStatement.close();
        connection.close();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error deleting user: " + e.getMessage());
    }
}

// Method to check if the username is available (not already in use)
private boolean isUsernameAvailable(String newUsername) {
    String dbUrl = Conn.URL; 
    String dbUsername = Conn.USER; 
    String dbPassword = Conn.PASSWORD; 

    try {
        // Establish a connection
        Connection connection = Conn.open();

        // SQL query to check if the username exists
        String query = "SELECT COUNT(*) FROM user_info WHERE username = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, newUsername);
        
        ResultSet resultSet = preparedStatement.executeQuery();
        resultSet.next();
        
        // If count > 0, username already exists, so return false
        return resultSet.getInt(1) == 0;
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error checking username availability: " + e.getMessage());
        return false;
    }
}


// Method to update user data in the database
private void updateUserInDatabase(String oldUsername, String newUsername, String password, String email, String phone) {
    String dbUrl = Conn.URL; 
    String dbUsername = Conn.USER; 
    String dbPassword = Conn.PASSWORD; 

    try {
        // Establish a connection
        Connection connection = Conn.open();
        
        // SQL query to update user data, including username
        String query = "UPDATE user_info SET username = ?, password = ?, email = ?, phone = ? WHERE username = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, newUsername);  // Set the new username
        preparedStatement.setString(2, password);    // Set the new password
        preparedStatement.setString(3, email);       // Set the new email
        preparedStatement.setString(4, phone);       // Set the new phone
        preparedStatement.setString(5, oldUsername); // The old username for identification
        
        // Execute the update
        int rowsAffected = preparedStatement.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "User updated successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Error updating user.");
        }
        
        // Close resources
        preparedStatement.close();
        connection.close();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error updating user: " + e.getMessage());
    }
}





}
