# MarketDetective

MarketDetective is a Java application that analyzes historical JPMorgan Chase (JPM) stock data to calculate daily returns, measure historical performance, and identify unusual market movements using statistical methods.

## The Problem

Historical stock prices are often stored in large CSV files containing numbers that are difficult to interpret directly. MarketDetective makes this data easier to understand by calculating daily returns, summarizing stock performance, and identifying unusual price movements.

## Features

- Import historical JPM stock data from a CSV file.
- Calculate daily stock returns using consecutive closing prices.
- Calculate average daily returns and standard deviation.
- Detect unusual stock movements using Z-scores.
- Analyze the complete historical dataset.
- Analyze stock performance within a custom date range.
- Validate input data and handle common errors.

## How It Works

1. The program reads historical JPM stock prices from `data/JPM.csv`.
2. It stores the stock information and calculates daily returns.
3. It calculates the average daily return and standard deviation.
4. It calculates a Z-score for each daily return.
5. Returns with an absolute Z-score greater than 2 are identified as unusual movements.
6. The user can analyze the complete dataset or select a custom date range.

## System Diagram

![MarketDetective System Diagram](docs/MarketDetective.png)

## Tech Stack

- **Language:** Java
- **Data Storage:** CSV file
- **Java Libraries:** Java I/O, ArrayList, Scanner, and Java Time API
- **Tools:** Git, GitHub, and Visual Studio Code

## How to Run

### Requirements

- Java Development Kit (JDK) installed.
- Git installed.

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/algorns4/MarketDetective.git
   ```

2. Navigate to the project directory:

   ```bash
   cd MarketDetective
   ```

3. Compile the application:

   ```bash
   javac src/MarketDetective.java
   ```

4. Run the application:

   ```bash
   java -cp src MarketDetective
   ```

## Usage

When the application starts, choose one of the following options:

1. Analyze all JPM data.
2. Analyze a custom date range.

For option 2, enter the start and end dates in `YYYY-MM-DD` format.

## Example Run

Example output when analyzing the complete dataset:

```text
Returns in selected period: 1257
Average Daily Return: 0.052%
Standard Deviation: 1.36%
Total anomalies: 72
```

The program also displays the dates, daily returns, and Z-scores of identified anomalies.

## Roadmap

- [x] Initialize the Java project and GitHub repository.
- [x] Import and read historical JPM CSV data.
- [x] Calculate daily stock returns.
- [x] Calculate average daily returns and standard deviation.
- [x] Detect unusual market movements using Z-scores.
- [x] Implement custom date range analysis.
- [x] Add input validation and error handling.
- [x] Create the system diagram.
- [ ] Record and publish the project demonstration.

## Demo

Coming soon.
## System Diagram

![MarketDetective System Diagram](docs/MarketDetective.png)
## Demo

[Watch the MarketDetective Project Demonstration](https://youtu.be/TRW1BzP_7ME)