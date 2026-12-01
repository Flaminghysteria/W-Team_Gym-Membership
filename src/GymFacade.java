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
}
