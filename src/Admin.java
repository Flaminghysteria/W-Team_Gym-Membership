import java.util.ArrayList;

public class Admin extends User{

    public Admin(){
        super("Admin,", "admin@wteamgym.com", "N/A", "admin", "k7#Rp9$vM2@x");
    }

    public Admin(String name, String email, String phone, String username, String password) {
        super(name, email, phone, username, password);
    }


    public ArrayList<User> manageMembers() {
        return FileHandler.loadUsers();
    }

    public void managePlans(ArrayList<MembershipPlan> plans, String action, String planName, double fee) {
        if (plans == null || planName == null || planName.trim().isEmpty()) {
            return;
        }

        if (action.equalsIgnoreCase("add")) {
            for (MembershipPlan p : plans) {
                if (p.getPlanName().equalsIgnoreCase(planName)) {
                    return; // Plan already exists
                }
            }
            plans.add(new MembershipPlan(planName, fee));
            return;
        }

        if (action.equalsIgnoreCase("update")) {
            for (MembershipPlan p : plans) {
                if (p.getPlanName().equalsIgnoreCase(planName)) {
                    p.setFee(fee);
                    return;
                }
            }
            return;
        }

        if (action.equalsIgnoreCase("remove")) {
            for (int i = 0; i < plans.size(); i++) {
                if (plans.get(i).getPlanName().equalsIgnoreCase(planName)) {
                    plans.remove(i);
                    return;
                }
            }
        }
    }

    public void manageSessions() {

    }

    // Inside Admin.java

    public void viewPayments() {
        new ViewPayments().setVisible(true);
    }
}
