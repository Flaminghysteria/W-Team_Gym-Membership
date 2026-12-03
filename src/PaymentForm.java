import javax.swing.*;
import java.awt.*;

public class PaymentForm extends JFrame{
    private JPanel panelMain;
    private JButton clickToPayButton;
    private JPanel qrCode;
    private JButton backButton;

    private String username;
    private String planDescription;
    private double totalAmount;

    public PaymentForm(){
        this("Member", "Monthly Pass", 1500.0);
    }
    public PaymentForm(String username, String planDescription, double totalAmount){
        this.username = username;
        this.planDescription = planDescription;
        this.totalAmount = totalAmount;

        setTitle("Payment");
        setContentPane(panelMain);
        panelMain.setPreferredSize(new Dimension(500, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon rawIcon = new ImageIcon(getClass().getResource("/images/QR_Code_Example.png"));
        Image scaledImage = rawIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel qrLabel = new JLabel(new ImageIcon(scaledImage));

        qrCode.setLayout(new BorderLayout());
        qrCode.add(qrLabel, BorderLayout.CENTER);

        clickToPayButton.setText("Click to Pay ₱" + String.format("%.2f", totalAmount));

        pack();
        setLocationRelativeTo(null);

        clickToPayButton.addActionListener(e -> {

            int paymentId = (int) (System.currentTimeMillis() % 100000);
            Payment payment = new Payment(
                    paymentId,
                    this.username,
                    this.planDescription,
                    this.totalAmount,
                    "GCash / QR"
            );

            FileHandler.savePayment(payment);


            JOptionPane.showMessageDialog(
                    this,
                    "Payment confirmed for " + this.username + "!\n" +
                            "Plan: " + payment.getPlanName() + "\n" +
                            "Amount Paid: ₱" + String.format("%.2f", payment.getAmount()) + "\n" +
                            "Receipt #: " + payment.getPaymentId(),
                    "Payment Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // 3. Move to Dashboard
            new Dashboard(this.username).setVisible(true);
            dispose();
        });

        backButton.addActionListener(e -> {
            if (this.planDescription.contains("Trainer")) {
                new ChooseYourTrainer(this.username, this.planDescription, this.totalAmount).setVisible(true);
            } else {
                new MembershipPlan2nd(this.username, false).setVisible(true);
            }
            dispose();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PaymentForm().setVisible(true);
        });
    }
}
