# Expense Tracker with CSV Persistence 💰

A personal finance tracker built in **Java 21** that reads and writes data to CSV files, with category-based analysis and monthly reports.

## Features

- 💸 Add, edit, delete expenses
- 📁 Data persisted to `expenses.csv` — open in Excel!
- 🔍 Filter by category or month
- 📊 Summary report — spending by category
- 🗂️ Categories: FOOD, TRAVEL, ENTERTAINMENT, BILLS, OTHER
- 📅 Date-based filtering and sorting

## Key Concepts Demonstrated

| Concept | Where Used |
|---|---|
| File I/O (CSV) | `BufferedReader`, `PrintWriter` for CSV read/write |
| Java Streams | Grouping, aggregating, filtering expenses |
| Collectors | `groupingBy`, `summingDouble` |
| LocalDate API | Date parsing and filtering |
| Comparator | Multi-key sorting |

## Project Structure

```
src/com/nikhil/expense/
├── Expense.java         # Expense entity with CSV serialization
├── ExpenseTracker.java  # Business logic + persistence
└── Main.java            # CLI entry point
```

## How to Run

```bash
# Compile
javac -d out src/com/nikhil/expense/*.java

# Run
java -cp out com.nikhil.expense.Main
```

## Sample CSV Output

```csv
id,description,amount,category,date
1,Lunch at office,250.50,FOOD,2024-01-15
2,Uber to airport,850.00,TRAVEL,2024-01-16
3,Netflix subscription,649.00,ENTERTAINMENT,2024-01-17
```

## Summary Report

```
╔════════════════════════════════════════════╗
║           EXPENSE SUMMARY REPORT          ║
╠════════════════════════════════════════════╣
║  FOOD                 :    ₹  12,450.00   ║
║  TRAVEL               :    ₹   8,200.00   ║
║  ENTERTAINMENT        :    ₹   3,100.00   ║
╠════════════════════════════════════════════╣
║  TOTAL                :    ₹  23,750.00   ║
╚════════════════════════════════════════════╝
```

---
*Built by [Nikhil Kumar](https://github.com/nikhil938112) for job portfolio*
