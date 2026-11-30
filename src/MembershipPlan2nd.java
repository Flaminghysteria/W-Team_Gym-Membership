import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MembershipPlan2nd extends JFrame {
    private JPanel panel1;
    private JButton monthlyPassButton;
    private JButton quarterlyPassButton;
    private JButton yearlyPassButton;
    private JLabel titleLabel;
    private boolean hasTrainer;
    private String username;

    public MembershipPlan2nd(boolean hasTrainer){
        this("Member", hasTrainer);
    }

    public MembershipPlan2nd(String username, boolean hasTrainer) {
        this.username = username;
        this.hasTrainer = hasTrainer;
        setTitle("Membership Plan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 320);
        setLocationRelativeTo(null);

        initComponents();
        initListeners();

        setContentPane(panel1);
    }

    private void initComponents() {
        panel1 = new JPanel(new BorderLayout(10, 10));
        panel1.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        titleLabel = new JLabel("Choose Your Membership Plan", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));

        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 0, 12));
        monthlyPassButton = new JButton("Monthly Pass");
        quarterlyPassButton = new JButton("Quarterly Pass");
        yearlyPassButton = new JButton("Yearly Pass");

        optionsPanel.add(monthlyPassButton);
        optionsPanel.add(quarterlyPassButton);
        optionsPanel.add(yearlyPassButton);

        panel1.add(titleLabel, BorderLayout.NORTH);
        panel1.add(optionsPanel, BorderLayout.CENTER);
    }

    private void initListeners() {
        monthlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Monthly Pass", 1500.0));
        quarterlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Quarterly Pass", 4000.0));
        yearlyPassButton.addActionListener((ActionEvent e) -> handleSelection("Yearly Pass", 14000.0));
    }

    private void handleSelection(String planName, double planPrice) {
        JOptionPane.showMessageDialog(
                this,
                "Selected plan: " + planName,
                "Membership Selection",
                JOptionPane.INFORMATION_MESSAGE
        );
        // TODO: Connect to MembershipPlan / Dashboard / Signup flow as needed
        if (hasTrainer) {
            new ChooseYourTrainer(this.username ,planName, planPrice).setVisible(true);
        } else {
            new PaymentForm(this.username ,planName, planPrice).setVisible(true);
        }
        dispose();
    }


}
