
import javax.swing.*;

public class TrainerProfile extends JFrame {

    private JPanel panel1;
    private JButton selectButton;
    private JLabel descriptionLabel;
    private JLabel trainerNameLabel;

    private final String trainerName;
    private String username;
    private String planName;
    private double planPrice;
    private static final double TRAINER_FEE = 800.0;

    public TrainerProfile(){
        this("Member", "Jarvis", "Monthly Pass", 1500.0);
    }


    public TrainerProfile(String username, String trainerName, String planName, double planPrice) {
        this.username = username;
        this.trainerName = trainerName;
        this.planName = planName;
        this.planPrice = planPrice;

        setTitle("Trainer Profile");
        setContentPane(panel1);
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        trainerNameLabel.setText(trainerName);

        descriptionLabel.setText(getDescription(trainerName));


        selectButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    panel1,
                    "Do you want to select " + trainerName
                            + " as your trainer?",
                    "Confirm Trainer",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                String fullPlanDescription = planName + " + Trainer (" + trainerName + ")";
                double totalAmount = planPrice + TRAINER_FEE;
                JOptionPane.showMessageDialog(
                        panel1,
                        trainerName
                                + " has been selected as your trainer!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                new PaymentForm(this.username, fullPlanDescription, totalAmount).setVisible(true);
                dispose();
            }
        });
    }

    public JButton getSelectButton() {
        return selectButton;
    }

    private String getDescription(String name) {

        if (name.equals("Jarvis")) {
            return "<html><div style='text-align: center;'>" +
                    "Hi! I'm Jarvis, a dedicated fitness trainer.<br>" +
                    "I specialize in strength training and<br>" +
                    "personalized workout programs.<br><br>" +
                    "My goal is to help you build confidence,<br>" +
                    "improve your fitness, and achieve your goals.<br>" +
                    "Let's work together toward a healthier you!" +
                    "</div></html>";
        }

        else if (name.equals("Harvey")) {
            return "<html><div style='text-align: center;'>" +
                    "Hi! I'm Harvey, a passionate fitness trainer.<br>" +
                    "I specialize in muscle development and<br>" +
                    "resistance training.<br><br>" +
                    "My goal is to help you build strength,<br>" +
                    "improve your technique, and reach your full potential.<br>" +
                    "Let's work together to become stronger!" +
                    "</div></html>";
        }

        else if (name.equals("Papart")) {
            return "<html><div style='text-align: center;'>" +
                    "Hi! I'm Papart, a dedicated fitness trainer.<br>" +
                    "I specialize in functional fitness and<br>" +
                    "endurance training.<br><br>" +
                    "My goal is to help you improve your stamina,<br>" +
                    "mobility, and overall physical performance.<br>" +
                    "Let's work together toward a healthier lifestyle!" +
                    "</div></html>";
        }

        return "Trainer information not available.";
    }


    public JPanel getPanel() {
        return panel1;
    }
}
