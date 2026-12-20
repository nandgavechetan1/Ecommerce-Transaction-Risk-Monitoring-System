package transaction_risk;


public class Transaction {

    private String id;
    private double amount;
    private String paymentStatus;
    private int failedLogins;
    private String device;

    private int score;
    private String riskLevel;

   
    public Transaction(String id, double amount,
                       String paymentStatus, int failedLogins,
                       String device) {

        this.id = id;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.failedLogins = failedLogins;
        this.device = device;
    }

   
    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public int getFailedLogins() {
        return failedLogins;
    }

    public String getDevice() {
        return device;
    }

    public int getScore() {
        return score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    
    public void setScore(int score) {
        this.score = score;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

   
    public String getFormattedAmount() {

        if (amount % 1 == 0) {
            return String.valueOf((int) amount);
        }

        return String.valueOf(amount);
    }
}
