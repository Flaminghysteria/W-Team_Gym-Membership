import java.time.LocalDate;
public class Payment {
    private int paymentId;
    private String username;
    private String planName;
    private double amount;
    private String paymentDate;
    private String method;
    private boolean paid;

    public Payment(int paymentId, String username, String planName, double amount, String method) {
        this.paymentId = paymentId;
        this.username = username;
        this.planName = planName;
        this.amount = amount;
        this.paymentDate = LocalDate.now().toString();
        this.method = method;
        this.paid = true;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public String getUsername() {return username;}

    public String getPlanName() {return planName;}

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getMethod() {
        return method;
    }

    public boolean hasPaid() {return paid;}
}
