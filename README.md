# MarketDetective
A personal Java project that analyzes historical JPMorgan Chase (JPM) stock data to calculate daily returns, identify unusual market movements, and explore basic financial statistics.
## Features

- Import historical JPM stock data from a CSV file.
- Calculate daily stock returns.
- Calculate average daily returns and standard deviation.
- Detect unusual stock movements using Z-scores.
- Analyze the complete historical dataset.
- Analyze stock performance within a custom date range.

## How to Run

1. Clone the repository.
2. Make sure Java is installed.
3. Open a terminal in the project directory.
4. Compile the application:

   javac src/MarketDetective.java

5. Run the application:

   java -cp src MarketDetective

## Usage

When the application starts, choose:

1. Analyze all JPM data.
2. Analyze a custom date range.

For option 2, enter the start and end dates in YYYY-MM-DD format.
## System Diagram

![MarketDetective System Diagram](docs/MarketDetective.drawio.png)