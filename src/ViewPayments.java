import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ViewPayments extends JFrame {
    private JPanel panelMain;
    private JTable paymentsTable;
    private JLabel totalRevenueLabel;
    private JButton backButton;

    public ViewPayments() {
        setTitle("View Payments - Admin");
        setContentPane(panelMain);
        setPreferredSize(new Dimension(550, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 1. Set up table columns
        String[] columnNames = {"ID", "Member", "Plan", "Amount", "Date", "Method"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        paymentsTable.setModel(model);

        // 2. Load payments from payments.txt
        double totalRevenue = 0.0;
        File file = new File("payments.txt");

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split("\\|");
                    if (parts.length >= 6) {
                        model.addRow(new Object[]{parts[0], parts[1], parts[2], "₱" + parts[3], parts[4], parts[5]});
                        totalRevenue += Double.parseDouble(parts[3]);
                    }
                }
            } catch (IOException e) {
                new ErrorHandler(this).JOptionPaneError("Failed to load payments: " + e.getMessage());
            }
        }

        totalRevenueLabel.setText("Total Revenue: ₱" + String.format("%.2f", totalRevenue));

        pack();
        setLocationRelativeTo(null);

        // 3. Back button returns to AdminProfile
        backButton.addActionListener(e -> {
            new AdminProfile().setVisible(true);
            dispose();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewPayments().setVisible(true));
    }
}