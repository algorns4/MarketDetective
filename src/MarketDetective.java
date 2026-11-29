
import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MarketDetective {

    public static void main(String[] args) throws IOException {

        // Read JPM historical data
        BufferedReader br = new BufferedReader(new FileReader("data/JPM.csv"));

        String line = br.readLine();
        line = br.readLine();

        ArrayList<Stock> trade = new ArrayList<>();

        while (line != null) {
            String[] values = line.split(",");

            String date = values[0];
            double open = Double.parseDouble(values[1]);
            double close = Double.parseDouble(values[2]);

            Stock trading = new Stock(date, open, close);
            trade.add(trading);

            line = br.readLine();
        }

        br.close();

        if (trade.size() < 3) {
            System.out.println("Not enough stock data to perform analysis.");
            return;
        }

        // Display analysis menu
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Market Detective ===");
        System.out.println("1. Analyze all JPM data");
        System.out.println("2. Analyze a custom date range");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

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
 