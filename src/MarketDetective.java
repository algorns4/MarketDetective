
import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MarketDetective {

    public static void main(String[] args) throws IOException {

        // Read JPM historical data
        File file = new File("data/JPM.csv");

      if (!file.exists()) {
      System.out.println("Error: JPM.csv file not found.");
     return;
              }
        BufferedReader br = new BufferedReader(new FileReader("data/JPM.csv"));

        String line = br.readLine();
        line = br.readLine();

        
ArrayList<Stock> trade = new ArrayList<>();

while (line != null) {

    // Skip empty lines
    if (line.isBlank()) {
        line = br.readLine();
        continue;
    }

    String[] values = line.split(",");

    // Check that the row contains exactly 3 columns
    if (values.length != 3) {
        System.out.println("Skipping invalid CSV row: " + line);
        line = br.readLine();
        continue;
    }

    try {
        String date = values[0];
        LocalDate.parse(date);
        double open = Double.parseDouble(values[1]);
        double close = Double.parseDouble(values[2]);
        if (!Double.isFinite(open) || !Double.isFinite(close)) {
          System.out.println("Skipping row with non-finite prices: " + line);
         line = br.readLine();
          continue;
    }
        if (open <= 0 || close <= 0) {
    System.out.println("Skipping row with invalid prices: " + line);
    line = br.readLine();
    continue;
}

        Stock trading = new Stock(date, open, close);
        trade.add(trading);

    } catch (NumberFormatException | DateTimeParseException e) {
        System.out.println("Skipping row with invalid prices: " + line);
    }

    line = br.readLine();
}

br.close();

        if (trade.size() < 3) {
            System.out.println("Not enough stock data to perform analysis.");
            return;
        }if (endDate.isBefore(firstDate) || startDate.isAfter(lastDate)) {
           System.out.println("The selected date range is outside the available JPM data.");
         return;
         }

        // Display analysis menu
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Market Detective ===");
        System.out.println("1. Analyze all JPM data");
        System.out.println("2. Analyze a custom date range");
        System.out.print("Choose an option: ");

        int choice;

      try {
    choice = Integer.parseInt(scanner.nextLine());

     } catch (NumberFormatException e) {
     System.out.println("Invalid input. Please enter 1 or 2.");
      return;
}

        LocalDate startDate = null;
        LocalDate endDate = null;

        if (choice == 2) {
            try {
                System.out.print("Enter start date (YYYY-MM-DD): ");
                startDate = LocalDate.parse(scanner.nextLine());

                System.out.print("Enter end date (YYYY-MM-DD): ");
                endDate = LocalDate.parse(scanner.nextLine());

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use YYYY-MM-DD.");
                return;
            }

            if (startDate.isAfter(endDate)) {
                System.out.println("Error: Start date must be before or equal to end date.");
                return;
            }         
              if (endDate.isBefore(firstDate) || startDate.isAfter(lastDate)) {
            System.out.println("The selected date range is outside the available JPM data.");
        return;
            }
        } else if (choice != 1) {
            System.out.println("Invalid option.");
            return;
        }

        // Calculate daily returns
        ArrayList<Double> ReturnsDaily = new ArrayList<>();

        for (int i = 1; i < trade.size(); i++) {
            double currentClose = trade.get(i).getClose();
            double previousClose = trade.get(i - 1).getClose();

            double dailyReturn =
                ((currentClose - previousClose) / previousClose) * 100;

            ReturnsDaily.add(dailyReturn);
        }

        // Filter returns based on the selected option
        ArrayList<Double> filteredReturns = new ArrayList<>();
        ArrayList<String> filteredDates = new ArrayList<>();

        for (int i = 0; i < ReturnsDaily.size(); i++) {

            LocalDate returnDate =
                LocalDate.parse(trade.get(i + 1).getDate());

            if (choice == 1 ||
                (!returnDate.isBefore(startDate) &&
                 !returnDate.isAfter(endDate))) {

                filteredReturns.add(ReturnsDaily.get(i));
                filteredDates.add(trade.get(i + 1).getDate());
            }
        }

        System.out.println("Returns in selected period: " + filteredReturns.size());

        if (filteredReturns.size() < 2) {
            System.out.println("Not enough returns in this period to calculate statistics.");
            return;
        }

        // Calculate average daily return
        double sum = 0.0;

        for (int i = 0; i < filteredReturns.size(); i++) {
            sum += filteredReturns.get(i);
        }

        double averageDailyReturn = sum / filteredReturns.size();

        System.out.println("Average Daily Return: " + averageDailyReturn + "%");

        // Calculate sample standard deviation
        double sumDeviation = 0.0;

        for (int i = 0; i < filteredReturns.size(); i++) {
            sumDeviation += Math.pow(
                filteredReturns.get(i) - averageDailyReturn, 2
            );
        }

        double standardDeviation = Math.sqrt(
            sumDeviation / (filteredReturns.size() - 1)
        );

        // Detect anomalies using Z-scores
        ArrayList<String> anomalyDates = new ArrayList<>();
        ArrayList<Double> anomalyReturns = new ArrayList<>();
        ArrayList<Double> anomalyZscores = new ArrayList<>();

        int countAnomaly = 0;

        if (standardDeviation == 0.0) {
            System.out.println("All returns are identical. No anomalies detected.");
            return;
        }

        for (int i = 0; i < filteredReturns.size(); i++) {

            double zScore =
                (filteredReturns.get(i) - averageDailyReturn) / standardDeviation;

            if (Math.abs(zScore) > 2) {
                countAnomaly++;

                anomalyDates.add(filteredDates.get(i));
                anomalyReturns.add(filteredReturns.get(i));
                anomalyZscores.add(zScore);
            }
        }

        // Display anomaly results
        System.out.println("Total anomalies: " + countAnomaly);

        for (int i = 0; i < anomalyDates.size(); i++) {
            System.out.println("Date: " + anomalyDates.get(i));
            System.out.println("Daily Return: " + anomalyReturns.get(i) + "%");
            System.out.println("Z-score: " + anomalyZscores.get(i));
        }
    }

    static class Stock {

        private String date;
        private double open;
        private double close;

        public Stock(String date, double open, double close) {
            this.date = date;
            this.open = open;
            this.close = close;
        }

        public String getDate() {
            return date;
        }

        public double getOpen() {
            return open;
        }

        public double getClose() {
            return close;
        }
    }
}
 