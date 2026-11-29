import javax.swing.*;

public class TrainerList extends JFrame {
    private JPanel trainerListPanel; // Set root JPanel's "field name" in TrainerList.form to trainerListPanel
    private JLabel adminEmailLabel;  // Optional: set "field name" in .form to match
    private JLabel listOfTrainersLabel; // Optional: set "field name" in .form to match
    private JButton jarvisButton;
    private JButton harveyButton;
    private JButton papartButton;

    public TrainerList() {

        setTitle("List of Trainers");
        setContentPane(trainerListPanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);

        if (jarvisButton != null) {
            jarvisButton.addActionListener(e -> {
                new TrainerDetails("Jarvis", null, null).setVisible(true);
                dispose();
            });
        }

        if (harveyButton != null) {
            harveyButton.addActionListener(e -> {
                new TrainerDetails("Harvey", "", "").setVisible(true);
                dispose();
            });
        }

        if (papartButton != null) {
            papartButton.addActionListener(e -> {
                new TrainerDetails("Papart", "", "").setVisible(true);
                dispose();
            });
        }
    }

    public JPanel getTrainerListPanel() {
        return trainerListPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TrainerList().setVisible(true);
        });
    }
}