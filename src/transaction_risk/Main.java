package transaction_risk;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        
        ArrayList<Transaction> list =
            DataLoader.loadData("data/bad_transactions.csv");

        if (list.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }

     
        ReportGenerator.showAll(list);

        ReportGenerator.showHighRisk(list);

        ReportGenerator.showSummary(list);

       
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("\nEnter Transaction ID (or exit): ");

            String id = sc.nextLine();

            if (id.equalsIgnoreCase("exit")) {
                break;
            }

            TransactionSearch.search(list, id);
        }

        System.out.println("Program Ended!");
        sc.close();
    }
}
