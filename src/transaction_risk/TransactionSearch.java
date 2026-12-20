package transaction_risk;


import java.util.ArrayList;

public class TransactionSearch {

    public static void search(ArrayList<Transaction> list,
                              String id) {

        boolean found = false;

        for (Transaction t : list) {

            if (t.getId().equalsIgnoreCase(id)) {

                System.out.println("Transaction Found!");
                System.out.println("ID: " + t.getId());
                System.out.println("Amount: " + t.getFormattedAmount());
                System.out.println("Status: " + t.getPaymentStatus());
                System.out.println("Score: " + t.getScore());
                System.out.println("Risk: " + t.getRiskLevel());

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Transaction Not Found!");
        }
    }
}
