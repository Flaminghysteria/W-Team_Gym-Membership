import javax.swing.*;
import java.awt.*;

public class AdminProfile extends JFrame{
    private JPanel panelMain;
    private JButton manageMembersButton;
    private JButton managePlansButton;
    private JButton manageSessionsButton;
    private JButton viewPaymentsButton;

    public AdminProfile(){
        setTitle("Admin Profile");
        setContentPane(panelMain);
        panelMain.setPreferredSize(new Dimension(500, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        manageMembersButton.addActionListener(e -> {
            new AdminProfile1st().setVisible(true);
            dispose();
        });

        managePlansButton.addActionListener(e -> {
            new AdminManagePlans().setVisible(true);
            dispose();
        });

        viewPaymentsButton.addActionListener(e -> {
            new Admin().viewPayments();
            dispose();
        });
    }
}
