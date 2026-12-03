import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {
    private JPanel panelMain;
    private JButton seeMembershipPlanButton;
    private JButton updateProfileButton;
    private JButton logoutButton;
    private String username;

    public Dashboard() {
        this("Member");
    }

    public Dashboard(String username) {
        this.username = username;

        JButton bookSessionsButton = new JButton("Book / View Sessions");
        JPanel wrapper = new JPanel(new BorderLayout(0, 10));
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        wrapper.add(panelMain, BorderLayout.CENTER);
        wrapper.add(bookSessionsButton, BorderLayout.SOUTH);

        setContentPane(wrapper);
        setTitle("Dashboard - " + username);
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        logoutButton.addActionListener(e -> {
            new WelcomePage().setVisible(true);
            dispose();
        });

        seeMembershipPlanButton.addActionListener(e -> {
            new MembershipPlan1st(this.username).setVisible(true);
            dispose();
        });

        bookSessionsButton.addActionListener(e -> {
            new MemberSessions(this.username).setVisible(true);
            dispose();
        });

        updateProfileButton.addActionListener(e -> {
            ArrayList<User> users = FileHandler.loadUsers();

            if (users != null) {
                for (User user : users) {
                    if (user.getUsername().equals(this.username)) {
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