import javax.swing.*;

public class MemberDetails extends JFrame {
    private JPanel detailsPanel;
    private JLabel memberNameLabel;
    private JTextField quarterlyPlanWTrainerTextField;
    private JTextField dueDateField;
    private JButton viewPaymentHistoryButton;
    private JButton backButton;

    public MemberDetails(String memberName, String plan, String dueDate) {

        setTitle("Member Details");
        setContentPane(detailsPanel);
        setSize(380, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        if (memberNameLabel != null && memberName != null) {
            memberNameLabel.setText(memberName);
        }
        if (quarterlyPlanWTrainerTextField != null && plan != null) {
            quarterlyPlanWTrainerTextField.setText(plan);
        }
        if (dueDateField != null && dueDate != null) {
            dueDateField.setText(dueDate);
        }

        // Added connection to PaymentHistory
        if (viewPaymentHistoryButton != null) {
            viewPaymentHistoryButton.addActionListener(e -> {
                new PaymentHistory(memberName, null, null).setVisible(true);
                dispose();
            });
        }
        backButton.addActionListener(e -> {
            new AdminProfile1st().setVisible(true);
            dispose();
        });

    }

    public JPanel getDetailsPanel() {
        return detailsPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MemberDetails(
                    "Jay",
                    "Quarterly Plan w/ Trainer",
                    "due November 28, 2026"
            ).setVisible(true);
        });
    }
}