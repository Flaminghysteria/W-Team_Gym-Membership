import javax.swing.*;
import java.awt.*;

public class GymLogin extends JFrame {

    private JTextField userName;
    private JPasswordField passwordField;
    private JButton logInButton;
    private JPanel panelMain;
    private JButton backButton;

    public GymLogin() {
        setTitle("Gym Login");
        setName("Gym Login");
        setContentPane(panelMain);
        panelMain.setPreferredSize(new Dimension(500, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        logInButton.addActionListener(e -> {

            String username = userName.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                new ErrorHandler(this).JOptionPaneError(
                        "Please enter both your username and password.");
                return;
            }

            if (username.equals("admin")) {
                Admin admin = new Admin();
                if (password.equals(admin.getPassword())) {
                    JOptionPane.showMessageDialog(this, "Welcome, Admin!");
                    new AdminProfile().setVisible(true);
                    dispose();
                } else {
                    new ErrorHandler(this).JOptionPaneError(
                            "Incorrect admin password.");
                }

                return;
            }


            UsersManager manager = new UsersManager();

            if (manager.login(username, password)) {

                for (User user : manager.getUsers()) {
                    if ((user.getName().equals(username) ||
                            user.getEmail().equals(username) ||
                            user.getPhone().equals(username) ||
                            user.getUsername().equals(username))
                            && user.getPassword().equals(password)) {

                        username = user.getUsername();
                        break;
                    }
                }

                JOptionPane.showMessageDialog(this,
                        "Welcome, " + username + "!");

                if (FileHandler.hasUserPaid(username)) {
                    new Dashboard(username).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "You don't have an active membership yet.\nPlease choose a plan to proceed.",
                            "Membership Required",
                            JOptionPane.INFORMATION_MESSAGE);


                    new MembershipPlan1st(username).setVisible(true);
                }
                dispose();

            } else {
                new ErrorHandler(this).JOptionPaneError("Invalid username or password.");
            }
            for (User user : manager.getUsers()) {
                if ((user.getName().equals(username) ||
                        user.getEmail().equals(username) ||
                        user.getPhone().equals(username) ||
                        user.getUsername().equals(username))
                        && user.getPassword().equals(password)) {

                    username = user.getUsername();
                    break;
                }
            }
        });

        backButton.addActionListener(e -> {
            new WelcomePage().setVisible(true);
            dispose();
        });
    }
}