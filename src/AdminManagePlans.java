import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AdminManagePlans extends JFrame {
    private JPanel panelMain;
    private JTextArea currentPlansTextArea;
    private JTextField textField1; // Plan Name
    private JTextField textField2; // Fee (PHP)
    private JButton addPlanButton;
    private JButton updateFeeButton;
    private JButton removePlanButton;
    private JButton backToAdminProfileButton;

    private final Admin admin = new Admin();
    private ArrayList<MembershipPlan> plans;

    public AdminManagePlans() {
        setTitle("Manage Membership Plans");
        setContentPane(panelMain);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelMain.setPreferredSize(new Dimension(500, 600));
        pack();
        setLocationRelativeTo(null);

        plans = FileHandler.loadPlans();
        refreshDisplay();

        addPlanButton.addActionListener(e -> {
            String name = textField1.getText().trim();
            String feeStr = textField2.getText().trim();

            if (name.isEmpty() || feeStr.isEmpty()) {
                new ErrorHandler(this).JOptionPaneError("Please enter both Plan Name and Fee.");
                return;
            }

            try {
                double fee = Double.parseDouble(feeStr);
                for (MembershipPlan p : plans) {
                    if (p.getPlanName().equalsIgnoreCase(name)) {
                        new ErrorHandler(this).JOptionPaneError("Plan already exists!");
                        return;
                    }
                }

                admin.managePlans(plans, "add", name, fee);
                FileHandler.savePlans(plans);
                refreshDisplay();
                clearInputs();
            } catch (NumberFormatException ex) {
                new ErrorHandler(this).JOptionPaneError("Please enter a valid numeric fee.");
            }
        });

        updateFeeButton.addActionListener(e -> {
            String name = textField1.getText().trim();
            String feeStr = textField2.getText().trim();

            if (name.isEmpty() || feeStr.isEmpty()) {
                new ErrorHandler(this).JOptionPaneError("Please enter the Plan Name and the New Fee.");
                return;
            }

            try {
                double fee = Double.parseDouble(feeStr);
                admin.managePlans(plans, "update", name, fee);
                FileHandler.savePlans(plans); // Update plans.txt
                refreshDisplay();
                clearInputs();
            } catch (NumberFormatException ex) {
                new ErrorHandler(this).JOptionPaneError("Please enter a valid numeric fee.");
            }
        });

        removePlanButton.addActionListener(e -> {
            String name = textField1.getText().trim();

            if (name.isEmpty()) {
                new ErrorHandler(this).JOptionPaneError("Please enter the Plan Name to remove.");
                return;
            }

            admin.managePlans(plans, "remove", name, 0.0);
            FileHandler.savePlans(plans); // Remove from plans.txt
            refreshDisplay();
            clearInputs();
        });

        backToAdminProfileButton.addActionListener(e -> {
            new AdminProfile().setVisible(true);
            dispose();
        });
    }

    private void refreshDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("      Current Plans & Rates\n");
        sb.append("=====================================\n\n");
        for (MembershipPlan p : plans) {
            sb.append("  •  ").append(String.format("%-15s", p.getPlanName()))
                    .append(" :   PHP ").append(String.format("%,.2f", p.getFee()))
                    .append("\n");
        }
        currentPlansTextArea.setText(sb.toString());
    }

    private void clearInputs() {
        textField1.setText("");
        textField2.setText("");
    }
}