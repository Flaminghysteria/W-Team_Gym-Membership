import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AdminManageSessions extends JFrame {

    private JPanel panelMain;
    private JTable sessionsTable;
    private JComboBox<String> trainerComboBox;
    private JTextField titleField;
    private JTextField dateField;
    private JTextField timeField;
    private JTextField slotLimitField;
    private JButton addSessionButton;
    private JButton updateSessionButton;
    private JButton deleteSessionButton;
    private JButton backToAdminProfileButton;

    private final GymFacade facade = new GymFacade();
    private ArrayList<Session> sessions;
    private DefaultTableModel tableModel;

    public AdminManageSessions() {
        setTitle("Manage Sessions - Admin");
        setContentPane(panelMain);
        panelMain.setPreferredSize(new Dimension(760, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        trainerComboBox.setModel(new DefaultComboBoxModel<>(new String[]{"Jarvis", "Harvey", "Papart"}));
        dateField.setText("2026-12-10");
        timeField.setText("09:00 AM");
        slotLimitField.setText("10");

        String[] columns = {"Trainer", "Title", "Date", "Time", "Booked / Limit", "Members"};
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

        sessionsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && sessionsTable.getSelectedRow() != -1) {
                int row = sessionsTable.getSelectedRow();
                trainerComboBox.setSelectedItem(tableModel.getValueAt(row, 0).toString());
                titleField.setText(tableModel.getValueAt(row, 1).toString());
                dateField.setText(tableModel.getValueAt(row, 2).toString());
                timeField.setText(tableModel.getValueAt(row, 3).toString());
                String bookedLimit = tableModel.getValueAt(row, 4).toString();
                slotLimitField.setText(bookedLimit.split("/")[1].trim());
            }
        });

        addSessionButton.addActionListener(e -> handleAdd());
        updateSessionButton.addActionListener(e -> handleUpdate());
        deleteSessionButton.addActionListener(e -> handleDelete());
        backToAdminProfileButton.addActionListener(e -> {
            new AdminProfile().setVisible(true);
            dispose();
        });
    }

    private void handleAdd() {
        String trainer = (String) trainerComboBox.getSelectedItem();
        String title = titleField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String limitStr = slotLimitField.getText().trim();

        if (!validateInputs(title, date, time, limitStr)) return;

        String error = facade.manageSession("add", -1, trainer, title, date, time, Integer.parseInt(limitStr));
        if (error != null) {
            new ErrorHandler(this).JOptionPaneError(error);
            return;
        }

        refreshTable();
        clearInputs();
        JOptionPane.showMessageDialog(this, "Session added successfully!");
    }

    private void handleUpdate() {
        int selectedRow = sessionsTable.getSelectedRow();
        if (selectedRow == -1) {
            new ErrorHandler(this).JOptionPaneError("Please select a session from the table to update.");
            return;
        }

        String trainer = (String) trainerComboBox.getSelectedItem();
        String title = titleField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String limitStr = slotLimitField.getText().trim();

        if (!validateInputs(title, date, time, limitStr)) return;

        String error = facade.manageSession("update", selectedRow, trainer, title, date, time, Integer.parseInt(limitStr));
        if (error != null) {
            new ErrorHandler(this).JOptionPaneError(error);
            return;
        }

        refreshTable();
        clearInputs();
        JOptionPane.showMessageDialog(this, "Session updated successfully!");
    }

    private void handleDelete() {
        int selectedRow = sessionsTable.getSelectedRow();
        if (selectedRow == -1) {
            new ErrorHandler(this).JOptionPaneError("Please select a session from the table to delete.");
            return;
        }

        Session target = sessions.get(selectedRow);
        String warning = (target.getBookedCount() > 0)
                ? "This session already has " + target.getBookedCount() + " booked member(s).\nDelete \"" + target.getTitle() + "\" anyway?"
                : "Are you sure you want to delete \"" + target.getTitle() + "\"?";

        int confirm = JOptionPane.showConfirmDialog(this, warning, "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String error = facade.manageSession("remove", selectedRow, null, null, null, null, 0);
        if (error != null) {
            new ErrorHandler(this).JOptionPaneError(error);
            return;
        }

        refreshTable();
        clearInputs();
    }

    private boolean validateInputs(String title, String date, String time, String limitStr) {
        if (title.isEmpty() || date.isEmpty() || time.isEmpty() || limitStr.isEmpty()) {
            new ErrorHandler(this).JOptionPaneError("Please fill out all session fields.");
            return false;
        }
        if (title.contains("|") || date.contains("|") || time.contains("|")) {
            new ErrorHandler(this).JOptionPaneError("Fields cannot contain the '|' character.");
            return false;
        }
        try {
            if (Integer.parseInt(limitStr) <= 0) {
                new ErrorHandler(this).JOptionPaneError("Slot limit must be greater than 0.");
                return false;
            }
        } catch (NumberFormatException ex) {
            new ErrorHandler(this).JOptionPaneError("Slot limit must be a valid whole number.");
            return false;
        }
        return true;
    }

    private void refreshTable() {
        sessions = facade.getSessions();
        tableModel.setRowCount(0);
        for (Session s : sessions) {
            String membersText = s.getBookedMembers().isEmpty()
                    ? "None"
                    : String.join(", ", s.getBookedMembers());
            tableModel.addRow(new Object[]{
                    s.getTrainerName(),
                    s.getTitle(),
                    s.getDate(),
                    s.getTime(),
                    s.getBookedCount() + " / " + s.getSlotLimit(),
                    membersText
            });
        }
    }

    private void clearInputs() {
        titleField.setText("");
        sessionsTable.clearSelection();
    }
}