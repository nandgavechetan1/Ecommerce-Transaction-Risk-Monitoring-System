package transaction_risk;


import java.io.*;
import java.util.*;

public class DataLoader {

    public static ArrayList<Transaction> loadData(String file) {

        ArrayList<Transaction> list = new ArrayList<>();
        ArrayList<String> rejected = new ArrayList<>();

        HashSet<String> ids = new HashSet<>();

        try {
            BufferedReader br = new BufferedReader(
                new FileReader(file)
            );

            String line;
            br.readLine(); 

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",");

                    String id = data[0].trim().toUpperCase();
                    double amount = Double.parseDouble(data[1].trim());
                    String status = data[2].trim().toUpperCase();
                    int logins = Integer.parseInt(data[3].trim());
                    String device = data[4].trim().toUpperCase();

                    // Validate data
                    if (id.isEmpty() || amount < 0 || logins < 0) {
                        throw new Exception("Invalid values");
                    }

                    if (!status.equals("SUCCESS") &&
                        !status.equals("FAILED") &&
                        !status.equals("PENDING")) {
                        throw new Exception("Invalid status");
                    }

                    if (!device.equals("KNOWN") &&
                        !device.equals("NEW")) {
                        throw new Exception("Invalid device");
                    }

                    if (ids.contains(id)) {
                        throw new Exception("Duplicate ID");
                    }

                    Transaction t = new Transaction(
                        id, amount, status, logins, device
                    );

                    RiskScorer.calculateRisk(t);

                    list.add(t);
                    ids.add(id);

                }
                catch (Exception e) {
                    rejected.add(line + " -> " + e.getMessage());
                }
            }

            br.close();

        }
        catch (IOException e) {
            System.out.println("File not found!");
        }

        System.out.println("Rejected records: " + rejected.size());

        for (String r : rejected) {
            System.out.println(r);
        }

        return list;
    }
}
