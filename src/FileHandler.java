import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class FileHandler {

    public static File fileCreator(){
        File file = new File("users.txt");
        try{
            if(!file.exists()){
                file.createNewFile();
            }
        }catch (IOException e){
            new ErrorHandler(null).JOptionPaneError(e.getMessage());
        }
        return file;
    }
    public static boolean saveUser(String name, String email, String phone, String username, String password) {
        if(findUser(name, email, phone, username)){
            return false;
        }
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileCreator(),true))){
            bw.write(name+"|"+email+"|"+phone+"|"+username+"|"+password);
            bw.newLine();
            return true;
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError(e.getMessage());
            return false;
        }
    }
    public static ArrayList<User> loadUsers(){
        ArrayList<User> users = new ArrayList<User>();
        try(BufferedReader br = new BufferedReader(new FileReader(fileCreator()))){
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split("\\|");
                if(parts.length >= 5){
                    User user = new User(parts[0], parts[1], (parts[2]), parts[3], parts[4]);
                    users.add(user);
                }
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError(e.getMessage());
            return null;
        }
        return users;
    }
    public static boolean findUser(String name, String email, String phone, String username){
        for(User user : loadUsers()){
            if(user.getName().equals(name) ||
                    user.getEmail().equals(email) ||
                    user.getPhone().equals(phone) ||
                    user.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    //bago nako gi add
    public static boolean updateUser(User updatedUser) {
        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(fileCreator()))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", -1);

                if (parts.length == 5) {
                    if (parts[3].equals(updatedUser.getUsername())) {

                        if (found) {
                            return false;
                        }

                        line = updatedUser.getName() + "|" +
                                updatedUser.getEmail() + "|" +
                                updatedUser.getPhone() + "|" +
                                updatedUser.getUsername() + "|" +
                                updatedUser.getPassword();

                        found = true;

                    } else if (parts[0].equals(updatedUser.getName()) ||
                            parts[1].equals(updatedUser.getEmail()) ||
                            parts[2].equals(updatedUser.getPhone())) {
                        return false;
                    }
                }

                lines.add(line);
            }

        } catch (IOException e) {
            return false;
        }

        if (!found) {
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileCreator()))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            return false;
        }

        return true;
    }

    public static boolean removeUser(User user){
        if(!findUser(user.getName(),user.getEmail(),user.getPhone(),user.getUsername())){
            new ErrorHandler(null).JOptionPaneError("Account does not exist.");
            return false;
        }
        ArrayList<String> lines=new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(fileCreator()))){
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split("\\|");
                if(parts[0].equals(user.getName())
                        && parts[1].equals(user.getEmail())
                        && parts[2].equals(user.getPhone())
                        && parts[3].equals(user.getUsername()))
                {
                    continue;
                }
                lines.add(line);
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError(e.getMessage());
            return false;
        }
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileCreator()))){
            for(String s: lines){
                bw.write(s);
                bw.newLine();
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError(e.getMessage());
            return false;
        }
        return true;
    }

    public static void plansFileCreator() {
        File file = new File("plans.txt");
        try {
            if (!file.exists()) {

                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    bw.write("Monthly|1500.0\n");
                    bw.write("Quarterly|4000.0\n");
                    bw.write("Yearly|14000.0\n");
                }
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Could not create plans.txt: " + e.getMessage());
        }
    }

    public static void savePlans(ArrayList<MembershipPlan> plans) {
        plansFileCreator();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("plans.txt", false))) { // false overwrites with the latest list
            for (MembershipPlan plan : plans) {
                bw.write(plan.getPlanName() + "|" + plan.getFee());
                bw.newLine();
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Error saving plans: " + e.getMessage());
        }
    }

    public static ArrayList<MembershipPlan> loadPlans() {
        plansFileCreator();
        ArrayList<MembershipPlan> plans = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("plans.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    plans.add(new MembershipPlan(parts[0], Double.parseDouble(parts[1])));
                }
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Error loading plans: " + e.getMessage());
        }
        return plans;
    }

    public static boolean hasUserPaid(String username) {
        File file = new File("payments.txt");
        if (!file.exists()) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 2 && parts[1].equalsIgnoreCase(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    public static boolean savePayment(Payment payment) {
        File file = new File("payments.txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) { // true = append
            bw.write(payment.getPaymentId() + "|" +
                    payment.getUsername() + "|" +
                    payment.getPlanName() + "|" +
                    payment.getAmount() + "|" +
                    payment.getPaymentDate() + "|" +
                    payment.getMethod());
            bw.newLine();
            return true;
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Failed to save payment: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Payment> getPaymentsForUser(String targetUsername) {
        ArrayList<Payment> userPayments = new ArrayList<>();
        File file = new File("payments.txt");
        if (!file.exists()) return userPayments;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6 && parts[1].equalsIgnoreCase(targetUsername)) {
                    int id = Integer.parseInt(parts[0]);
                    String user = parts[1];
                    String plan = parts[2];
                    double amount = Double.parseDouble(parts[3]);
                    String date = parts[4];
                    String method = parts[5];

                    userPayments.add(new Payment(id, user, plan, amount, method));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return userPayments;
    }

    public static void sessionsFileCreator() {
        File file = new File("sessions.txt");
        try {
            if (!file.exists()) file.createNewFile();
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Could not create sessions.txt: " + e.getMessage());
        }
    }

    public static void saveSessions(ArrayList<Session> sessions) {
        sessionsFileCreator();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("sessions.txt", false))) {
            for (Session s : sessions) {
                bw.write(
                        s.getTrainerName() + "|" +
                                s.getTitle() + "|" +
                                s.getDate() + "|" +
                                s.getTime() + "|" +
                                s.getSlotLimit() + "|" +
                                s.getBookedMembersForFile()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            new ErrorHandler(null).JOptionPaneError("Error saving sessions: " + e.getMessage());
        }
    }

    public static ArrayList<Session> loadSessions() {
        sessionsFileCreator();
        ArrayList<Session> sessions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("sessions.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    ArrayList<String> booked = new ArrayList<>();
                    if (!parts[5].equals("NONE")) {
                        booked.addAll(Arrays.asList(parts[5].split(",")));
                    }
                    sessions.add(new Session(
                            parts[0], parts[1], parts[2], parts[3],
                            Integer.parseInt(parts[4]),
                            booked
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            new ErrorHandler(null).JOptionPaneError("Error loading sessions: " + e.getMessage());
        }
        return sessions;
    }
}
