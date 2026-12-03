import java.util.ArrayList;

public class Admin extends User{
    public static final String DEFAULT_USERNAME = "admin";
    public static final String DEFAULT_PASSWORD = "k7#Rp9$vM2@x";

    public Admin(){
        super("Admin,", "admin@wteamgym.com", "N/A",  DEFAULT_USERNAME, DEFAULT_PASSWORD);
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

    public String manageSessions(
            ArrayList<Session> sessions,
            String action,
            int index,
            String trainerName,
            String title,
            String date,
            String time,
            int slotLimit
    ) {
        if(sessions == null || action == null) return "Invalid session list";

        if(action.equalsIgnoreCase("add")){
            if(slotLimit <= 0) return "Slot limit must be greater than 0.";
            for(Session s : sessions){
                if(s.getTrainerName().equalsIgnoreCase(trainerName) && s.getDate().equalsIgnoreCase(date)
                    && s.getTime().equalsIgnoreCase(time)){
                    return trainerName + " already has a session scheduled at that date and time.";
                }
            }
            sessions.add(new Session(trainerName, title, date, time, slotLimit));
            return null;
        }

        if (index < 0 || index >= sessions.size()) {
            return "Please select a valid session.";
        }

        if (action.equalsIgnoreCase("update")) {
            if (slotLimit <= 0) return "Slot limit must be greater than 0.";
            Session s = sessions.get(index);
            if (slotLimit < s.getBookedCount()) {
                return "Slot limit cannot be less than currently booked members (" + s.getBookedCount() + ").";
            }
            for (int i = 0; i < sessions.size(); i++) {
                Session other = sessions.get(i);
                if (i != index
                        && other.getTrainerName().equalsIgnoreCase(trainerName)
                        && other.getDate().equalsIgnoreCase(date)
                        && other.getTime().equalsIgnoreCase(time)) {
                    return trainerName + " already has another session at that date and time.";
                }
            }
            s.setTrainerName(trainerName);
            s.setTitle(title);
            s.setDate(date);
            s.setTime(time);
            s.setSlotLimit(slotLimit);
            return null;
        }

        if (action.equalsIgnoreCase("remove")) {
            sessions.remove(index);
            return null;
        }

        return "Unknown action.";
    }

    public void viewPayments() {
        new ViewPayments().setVisible(true);
    }
}
