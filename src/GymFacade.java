import javax.swing.JFrame;
import java.util.ArrayList;

public class GymFacade {

    private final UsersManager usersManager;

    public GymFacade() {
        this.usersManager = new UsersManager();
    }

    public boolean registerUser(
            JFrame parent,
            String name,
            String email,
            String phone,
            String username,
            String password
    ) {
        if (FileHandler.findUser(name, email, phone, username)) {
            new ErrorHandler(parent).JOptionPaneError("Account information already exists.");
            return false;
        }
        return usersManager.signup(name, email, phone, username, password);
    }

    public boolean processMembershipPayment(
            JFrame parent,
            int paymentId,
            String username,
            String planName,
            double amount,
            String method
    ) {
        Payment payment = new Payment(paymentId, username, planName, amount, method);
        boolean saved = FileHandler.savePayment(payment);
        if (!saved) {
            new ErrorHandler(parent).JOptionPaneError("Unable to record payment.");
            return false;
        }
        return true;
    }

    public boolean hasActivePlan(String username) {
        return FileHandler.hasUserPaid(username);
    }

    public ArrayList<Payment> getUserPayments(String username) {
        return FileHandler.getPaymentsForUser(username);
    }

    public boolean loginAdmin(String username, String password) {
        return usersManager.loginAdmin(username, password);
    }

    public boolean loginMember(String userInput, String password) {
        return usersManager.login(userInput, password);
    }

    public ArrayList<Session> getSessions() {
        return FileHandler.loadSessions();
    }

    public String manageSession(String action, int index, String trainer, String title, String date, String time, int limit) {
        Admin admin = (Admin) UserFactory.createUser("ADMIN", "Admin", "admin@wteamgym.com", "N/A",
                Admin.DEFAULT_USERNAME, Admin.DEFAULT_PASSWORD);
        ArrayList<Session> sessions = FileHandler.loadSessions();
        String error = admin.manageSessions(sessions, action, index, trainer, title, date, time, limit);
        if (error == null) FileHandler.saveSessions(sessions);
        return error;
    }

    public String bookSession(String username, int index) {
        if (!hasActivePlan(username)) return "NO_PLAN";
        ArrayList<Session> sessions = FileHandler.loadSessions();
        if (index < 0 || index >= sessions.size()) return "Session not found.";
        Session s = sessions.get(index);
        if (s.isBookedBy(username)) return "You have already booked this session.";
        if (s.isFull()) return "This session is already full.";
        s.book(username);
        FileHandler.saveSessions(sessions);
        return null;
    }

    public String cancelSession(String username, int index) {
        ArrayList<Session> sessions = FileHandler.loadSessions();
        if (index < 0 || index >= sessions.size()) return "Session not found.";
        Session s = sessions.get(index);
        if (!s.cancel(username)) return "You do not have a booking for this session.";
        FileHandler.saveSessions(sessions);
        return null;
    }
}
