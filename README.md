# Country Statistics – Variant 10

## Project Description
Java application for analyzing country statistics using CSV data and a SQLite database.

## Technologies
- Java 21
- Maven
- SQLite
- JDBC
- CSV data processing

## Implemented Tasks

1. Read country data from a CSV file.
2. Create country objects.
3. Create a SQLite database with normalized tables (3NF).
4. Save 214 countries into the database.
5. Calculate the percentage of internet users by subregion.
6. Find the country with the minimum number of internet users in Eastern Europe.
7. Display countries with internet user percentages between 75% and 85%.
8. Display the top 10 countries by population.
9. Generate a graph of internet user percentage by subregion.

## Project Structure
- `Country.java` – Country model.
- `CsvReader.java` – CSV file reader.
- `Database.java` – SQLite database operations.
- `Main.java` – Main application.
- `Statistics.java` – Statistical calculations and graph generation.

## Execution
Run the `Main.java` file from IntelliJ IDEA.

## Results
- 214 countries successfully loaded.
- Database created successfully.
- Variant 10 statistical tasks executed.
- Graph saved as `SubregionStatistics.png`.

## Author
Sourav Roy



## Screenshots

### 1. Internet Users by Subregion
![Subregion Statistics](Result%20screenshoot/01_Subregion_Statistics.jpg)

### 2. Minimum Internet Users in Eastern Europe
![Minimum Eastern Europe](Result%20screenshoot/02_Minimum_Eastern_Europe.jpg)

### 3. Countries with 75%-85% Internet Users
![Countries 75-85](Result%20screenshoot/03_Countries_75_85.jpg)

### 4. Internet Users Percentage Graph
![Subregion Graph](Result%20screenshoot/04_SubregionStatistics.png)

### 5. Database – 214 Countries
![Database Results](Result%20screenshoot/05_Database_214_Countries.jpg)

### 6. Database Table Counts

![Database Table Counts](Result%20screenshoot/06_Database_Table_Counts.jpg)

### 7. Database Relationships

![Database Relationships](Result%20screenshoot/07_Database_Relationships.jpg)
