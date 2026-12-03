import java.util.ArrayList;
public class Session {
    private String trainerName;
    private String title;
    private String date;
    private String time;
    private int slotLimit;
    private ArrayList<String> bookedMembers;

    public Session(String trainerName, String title, String date, String time, int slotLimit) {
        this(trainerName, title, date, time, slotLimit, new ArrayList<>());
    }

    public Session(String trainerName, String title, String date, String time, int slotLimit, ArrayList<String> bookedMembers) {
        this.trainerName = trainerName;
        this.title = title;
        this.date = date;
        this.time = time;
        this.slotLimit = slotLimit;
        this.bookedMembers = (bookedMembers != null) ? bookedMembers : new ArrayList<>();
    }


    public String getTrainerName() {return trainerName;}
    public String getTitle() {return title;}
    public String getDate() {return date;}
    public String getTime() {return time;}
    public int getSlotLimit() {return slotLimit;}
    public ArrayList<String> getBookedMembers(){return bookedMembers;}
    public void setTrainerName(String trainerName){this.trainerName = trainerName;}
    public void setTitle(String title) {this.title = title;}
    public void setDate(String date) {this.date = date;}
    public void setTime(String time) {this.time = time;}
    public void setSlotLimit(int slotLimit) {this.slotLimit = slotLimit;}

    public int getBookedCount(){
        return bookedMembers.size();
    }

    public int getAvailableSlots(){
        return Math.max(0, slotLimit - bookedMembers.size());
    }

    public boolean isFull(){
        return bookedMembers.size() >= slotLimit;
    }

    public boolean isBookedBy(String username){
        if(username == null) return false;
        return bookedMembers.stream().anyMatch(m -> m.equalsIgnoreCase(username.trim()));
    }

    public boolean book(String username){
        if(username == null || username.trim().isEmpty() || username.trim().equalsIgnoreCase("NONE")){
            return false;
        }

        if(isFull() || isBookedBy(username)){
            return false;
        }

        bookedMembers.add(username.trim());
        return true;
    }

    public boolean cancel(String username){
        if(username == null) return false;
        return bookedMembers.removeIf(m -> m.equalsIgnoreCase(username.trim()));
    }

    public String getBookedMembersForFile(){
        return bookedMembers.isEmpty() ? "NONE" : String.join(",", bookedMembers);
    }
}
