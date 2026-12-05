import javax.swing.*;
import java.util.ArrayList;

public class PaymentHistory extends JFrame {
    private JPanel historyPanel;
    private JLabel memberNameLabel;
    private JLabel titleLabel;
    private JLabel payment1;
    private JLabel payment2;
    private JButton backButton;

    public PaymentHistory(String memberName, String firstPayment, String secondPayment) {

        setTitle("Payment History");
        setContentPane(historyPanel);
        setSize(380, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ArrayList<Payment> history = FileHandler.getPaymentsForUser("johndoe");

        for (Payment p : history) {
            System.out.println("Receipt #" + p.getPaymentId() + ": ₱" + p.getAmount() + " on " + p.getPaymentDate());
        }

        if (memberNameLabel != null && memberName != null) {
            memberNameLabel.setText(memberName);
        }
        if (payment1 != null && firstPayment != null) {
            payment1.setText(firstPayment);
        }
        if (payment2 != null && secondPayment != null) {
            payment2.setText(secondPayment);
        }

        backButton.addActionListener(e -> {
            new AdminProfile1st().setVisible(true);
            dispose();
        });
    }

    public JPanel getHistoryPanel() {
        return historyPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PaymentHistory(
                    "Jay",
                    "₱ 2,985..........November 8, 2026",
                    "₱ 2,985..........November 18, 2026"
            ).setVisible(true);
        });
    }
}