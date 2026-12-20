package transaction_risk;



public class RiskScorer {

    public static void calculateRisk(Transaction t) {

        int score = 0;

    
        if (t.getAmount() >= 10000) {
            score = score + 2;
        }

        
        if (t.getFailedLogins() >= 3) {
            score = score + 2;
        }

      
        if (t.getDevice().equals("NEW")) {
            score = score + 1;
        }

      
        t.setScore(score);

     
        if (score <= 1) {
            t.setRiskLevel("LOW");
        }
        else if (score <= 3) {
            t.setRiskLevel("MEDIUM");
        }
        else {
            t.setRiskLevel("HIGH");
        }
    }
}
