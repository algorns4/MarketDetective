import java.io.*;
import java.util.*;

public class MarketDetective {

    public static void main(String[] args) throws IOException {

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
              ArrayList<Double> ReturnsDaily = new ArrayList<>();  
           for(int i = 1; i<trade.size();i++){
       double CurrentClose = trade.get(i).getClose();
      double previousClose = trade.get(i-1).getClose();
      double dailyReturn =((CurrentClose-previousClose)/previousClose)*100;
     ReturnsDaily.add(dailyReturn);
      
   } double sum = 0.0;
   for(int i = 0;i<ReturnsDaily.size();i++){
    sum+=ReturnsDaily.get(i);
   } 
   double averageDailyReturn = sum/ReturnsDaily.size();
      System.out.println("Average Daily Return: " + averageDailyReturn+ "%");
      double Sumdeviation = 0.0;    
      for(int i =0;i<ReturnsDaily.size();i++){
        Sumdeviation+= Math.pow (ReturnsDaily.get(i)-averageDailyReturn,2);
       
      } double Standardeviation = Math.sqrt((Sumdeviation/(ReturnsDaily.size()-1)));

      ArrayList<String> anomalyDates = new ArrayList<>();
     ArrayList<Double> anomalyReturns = new ArrayList<>();
     ArrayList<Double> anomalyZscores = new ArrayList<>();
       double Zscore =0.0;
       int Countanomaly=0;
       for(int i =0; i<ReturnsDaily.size();i++){
        Zscore = (ReturnsDaily.get(i)-averageDailyReturn)/Standardeviation;
       
        if(Math.abs(Zscore)>2){
            Countanomaly++;
            anomalyDates.add(trade.get(i+1).getDate());
           anomalyReturns.add(ReturnsDaily.get(i));
            anomalyZscores.add(Zscore);
            
            
        }
       } System.out.println("Total anomalies: " + Countanomaly);
       System.out.println(anomalyDates.size());
System.out.println(anomalyReturns.size());
System.out.println(anomalyZscores.size());

       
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
        } }
}