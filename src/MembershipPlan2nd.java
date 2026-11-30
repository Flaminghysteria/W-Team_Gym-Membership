import javax.swing.*;
import java.awt.event.ActionEvent;

public class MembershipPlan2nd extends JFrame {
    private JPanel panel1;
    private JButton monthlyPassButton;
    private JButton quarterlyPassButton;
    private JButton yearlyPassButton;
    private JButton backButton;
    private boolean hasTrainer;
    private String username;

    public MembershipPlan2nd(boolean hasTrainer) {
        this("Member", hasTrainer);
    }

    public MembershipPlan2nd(String username, boolean hasTrainer) {
        this.username = username;
        this.hasTrainer = hasTrainer;

        setTitle("Membership Plan");
        setContentPane(panel1);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 320);
        setLocationRelativeTo(null);

        initListeners();
    }

    private void initListeners() {
        monthlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Monthly Pass", 1500.0));
        quarterlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Quarterly Pass", 4000.0));
        yearlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Yearly Pass", 14000.0));

        backButton.addActionListener(e -> {
            new MembershipPlan1st(this.username).setVisible(true);
            dispose();
        });
    }

    private void handleSelection(String planName, double planPrice) {
        JOptionPane.showMessageDialog(
                this,
                "Selected plan: " + planName,
                "Membership Selection",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (hasTrainer) {
            new ChooseYourTrainer(this.username, planName, planPrice).setVisible(true);
        } else {
            new PaymentForm(this.username, planName, planPrice).setVisible(true);
        }
        dispose();
    }
}