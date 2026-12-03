import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MemberSessions extends JFrame {

    private JPanel panelMain;
    private JLabel headerLabel;
    private JTable sessionsTable;
    private JButton bookSessionButton;
    private JButton cancelBookingButton;
    private JButton backButton;

    private final GymFacade facade = new GymFacade();
    private final String username;
    private ArrayList<Session> sessions;
    private DefaultTableModel tableModel;

    public MemberSessions(String username) {
        this.username = username;

        setTitle("Training Sessions - " + username);
        setContentPane(panelMain);
        panelMain.setPreferredSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        headerLabel.setText("Available Training Sessions (Member: " + username + ")");

        String[] columns = {"Trainer", "Title", "Date", "Time", "Slots Left", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        sessionsTable.setModel(tableModel);
        sessionsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        pack();
        setLocationRelativeTo(null);

        refreshTable();

        bookSessionButton.addActionListener(e -> handleBook());
        cancelBookingButton.addActionListener(e -> handleCancel());
        backButton.addActionListener(e -> {
            new Dashboard(this.username).setVisible(true);
            dispose();
        });
    }

    private void handleBook() {
        int row = sessionsTable.getSelectedRow();
        if (row == -1) {
            new ErrorHandler(this).JOptionPaneError("Please select a session first.");
            return;
        }

        String title = sessions.get(row).getTitle();
        String error = facade.bookSession(username, row);
        if ("NO_PLAN".equals(error)) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You need an active membership to book a session.\nWould you like to choose a plan and pay now?",
                    "Membership Required",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                new MembershipPlan1st(username).setVisible(true);
                dispose();
            }
            return;
        }
        if (error != null) {
            new ErrorHandler(this).JOptionPaneError(error);
            return;
        }

        refreshTable();
        JOptionPane.showMessageDialog(
                this,
                "Booking confirmed for " + title + "!",
                "Booking Confirmed",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void handleCancel() {
        int row = sessionsTable.getSelectedRow();
        if (row == -1) {
            new ErrorHandler(this).JOptionPaneError("Please select a session first.");
            return;
        }

        String title = sessions.get(row).getTitle();
        String error = facade.cancelSession(username, row);
        if (error != null) {
            new ErrorHandler(this).JOptionPaneError(error);
            return;
        }

        refreshTable();
        JOptionPane.showMessageDialog(
                this,
                "Booking cancelled for " + title + ".",
                "Booking Cancelled",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void refreshTable() {
        sessions = facade.getSessions();
        tableModel.setRowCount(0);
        for (Session s : sessions) {
            String status = s.isBookedBy(username) ? "Booked"
                    : (s.isFull() ? "Full" : "Available");

            tableModel.addRow(new Object[]{
                    s.getTrainerName(),
                    s.getTitle(),
                    s.getDate(),
                    s.getTime(),
                    s.getAvailableSlots() + " / " + s.getSlotLimit(),
                    status
            });
        }
    }
}