import javax.swing.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {
    private JPanel panelMain;
    private JButton seeMembershipPlanButton;
    private JButton updateProfileButton;
    private JButton logoutButton;

    private String username;

    // public Dashboard() {
    public Dashboard(String username) {
        this.username = username;

        setContentPane(panelMain);
        setTitle("Dashboard");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        logoutButton.addActionListener(e -> {
            new WelcomePage().setVisible(true);
            dispose();
        });

        seeMembershipPlanButton.addActionListener(e -> {
            // new MembershipPlan1st().setVisible(true);
            new MembershipPlan1st(username).setVisible(true);
            dispose();
        });

        // Added Update Profile functionality
        updateProfileButton.addActionListener(e -> {

            ArrayList<User> users = FileHandler.loadUsers();

            if (users != null) {
                for (User user : users) {
                    if (user.getUsername().equals(username)) {
                        new UpdateProfile(user).setVisible(true);
                        dispose();
                        return;
                    }
                }
            }

            new ErrorHandler(this).JOptionPaneError(
                    "User not found.");
        });
    }
}