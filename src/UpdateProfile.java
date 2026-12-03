import javax.swing.*;

public class UpdateProfile extends JFrame {
    private JPanel mainPanel;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton cancelButton;
    private JButton saveButton;

    private User user;

    public UpdateProfile(User user) {
        this.user = user;

        setTitle("Update Profile");
        setContentPane(mainPanel);
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Display existing user information
        nameField.setText(user.getName());
        emailField.setText(user.getEmail());
        phoneField.setText(user.getPhone());
        usernameField.setText(user.getUsername());

        // Prevent username modification
        usernameField.setEditable(false);

        // Save changes
        saveButton.addActionListener(e -> saveProfile());

        // Return to Dashboard
        cancelButton.addActionListener(e -> {
            new Dashboard(user.getUsername()).setVisible(true);
            dispose();
        });
    }

    private void saveProfile() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Check required fields
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            new ErrorHandler(this).JOptionPaneError(
                    "Please complete all required fields.");
            return;
        }

        // Check email
        if (!email.contains("@")) {
            new ErrorHandler(this).JOptionPaneError(
                    "Please enter a valid email address.");
            return;
        }

        // Keep the old password if no new password is entered
        if (password.isEmpty()) {
            password = user.getPassword();
        }

        // Protect the existing file format
        String data = name + email + phone + password;

        if (data.contains("|") || data.contains("\n")
                || data.contains("\r")) {
            new ErrorHandler(this).JOptionPaneError(
                    "Please do not use | or line breaks.");
            return;
        }

        // Create a User object with the updated information
        User updatedUser = new User(
                name,
                email,
                phone,
                user.getUsername(),
                password
        );

        // Save the updated user information
        if (FileHandler.updateUser(updatedUser)) {
            JOptionPane.showMessageDialog(
                    this, "Profile updated successfully!");

            new Dashboard(user.getUsername()).setVisible(true);
            dispose();

        } else {
            new ErrorHandler(this).JOptionPaneError(
                    "Unable to update profile.");
        }
    }
}