import javax.swing.*;

public class PaymentHistory extends JFrame {
    private JPanel historyPanel; // Set root JPanel's "field name" in PaymentHistory.form to historyPanel
    private JLabel memberNameLabel; // Optional: set "field name" in .form if you want to update it dynamically
    private JLabel titleLabel;      // Optional: set "field name" in .form if you want to update it dynamically
    private JLabel payment1;
    private JLabel payment2;

    public PaymentHistory(String memberName, String firstPayment, String secondPayment) {

        setTitle("Payment History");
        setContentPane(historyPanel);
        setSize(380, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        if (memberNameLabel != null && memberName != null) {
            memberNameLabel.setText(memberName);
        }
        if (payment1 != null && firstPayment != null) {
            payment1.setText(firstPayment);
        }
        if (payment2 != null && secondPayment != null) {
            payment2.setText(secondPayment);
        }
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