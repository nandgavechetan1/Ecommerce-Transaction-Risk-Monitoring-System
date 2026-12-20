package transaction_risk;


import java.util.ArrayList;

public class ReportGenerator {

    
    public static void showAll(ArrayList<Transaction> list) {

        System.out.println("\n===== ALL TRANSACTIONS =====");

        System.out.printf("%-10s %-12s %-10s %-8s %-10s%n",
                "ID", "Amount", "Status", "Score", "Risk");

        for (Transaction t : list) {

            System.out.printf("%-10s %-12s %-10s %-8d %-10s%n",
                    t.getId(),
                    t.getFormattedAmount(),
                    t.getPaymentStatus(),
                    t.getScore(),
                    t.getRiskLevel());
        }
    }

   
    public static void showHighRisk(ArrayList<Transaction> list) {

        System.out.println("\n===== HIGH RISK TRANSACTIONS =====");

        
        for (int i = 0; i < list.size(); i++) {

            for (int j = i + 1; j < list.size(); j++) {

                Transaction a = list.get(i);
                Transaction b = list.get(j);

                if (b.getScore() > a.getScore()) {
                    list.set(i, b);
                    list.set(j, a);
                }
                else if (b.getScore() == a.getScore() &&
                         b.getId().compareTo(a.getId()) < 0) {

                    list.set(i, b);
                    list.set(j, a);
                }
            }
        }

        for (Transaction t : list) {

            if (t.getRiskLevel().equals("HIGH")) {

                System.out.println(
                    t.getId() + " - Score: " + t.getScore()
                );
            }
        }
    }

    // Business_Summary
    public static void showSummary(ArrayList<Transaction> list) {

        int success = 0;
        int failed = 0;
        int pending = 0;

        int low = 0;
        int medium = 0;
        int high = 0;

        double totalAmount = 0;

        Transaction highest = list.get(0);

        for (Transaction t : list) {

            
            if (t.getPaymentStatus().equals("SUCCESS")) {
                success++;
                totalAmount += t.getAmount();
            }
            else if (t.getPaymentStatus().equals("FAILED")) {
                failed++;
            }
            else if (t.getPaymentStatus().equals("PENDING")) {
                pending++;
            }

           
            if (t.getRiskLevel().equals("LOW")) {
                low++;
            }
            else if (t.getRiskLevel().equals("MEDIUM")) {
                medium++;
            }
            else {
                high++;
            }

        
            if (t.getAmount() > highest.getAmount() ||
               (t.getAmount() == highest.getAmount() &&
                t.getId().compareTo(highest.getId()) < 0)) {

                highest = t;
            }
        }

        double percentage = (success * 100.0) / list.size();

        System.out.println("\n===== BUSINESS SUMMARY =====");

        System.out.println("Total Transactions: " + list.size());
        System.out.println("Successful: " + success);
        System.out.println("Failed: " + failed);
        System.out.println("Pending: " + pending);

        System.out.println("Successful Payment Value: INR " + totalAmount);
        System.out.println("Success Rate: " + percentage + "%");

        System.out.println("LOW: " + low);
        System.out.println("MEDIUM: " + medium);
        System.out.println("HIGH: " + high);

        System.out.println("Highest Transaction: " +
                highest.getId() + " - INR " +
                highest.getFormattedAmount());
    }
}

