# Ecommerce-Transaction-Risk-Monitoring-System
Java-based E-commerce Transaction Risk Monitoring System developed for the Campus to Corporate Industry Readiness Challenge.
# E-commerce Transaction Risk Monitoring System

## About the Project

This project was developed as part of the **Campus to Corporate – Industry Readiness Challenge** organized by UNIQUE System Skills (INDIA) Pvt. Ltd.

The E-commerce Transaction Risk Monitoring System is a Java-based application designed to identify potentially suspicious online transactions.

It calculates a risk score for each transaction based on the transaction amount, failed login attempts, and device information.

Based on the calculated score, transactions are classified into LOW, MEDIUM, and HIGH risk categories.

## Objectives

- Accept and process transaction records.
- Calculate risk scores automatically.
- Classify transactions into risk categories.
- Identify high-risk transactions for manual review.
- Generate a business summary.
- Search transactions using transaction ID.
- Validate input data and handle duplicate records.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- File Handling
- Conditional Statements
- Loops
- Scanner
- CSV File

## Risk Calculation Rules

| Condition | Points |
|---|---:|
| Amount >= ₹10,000 | +2 |
| Failed logins >= 3 | +2 |
| Device = NEW | +1 |

### Risk Classification

| Score | Risk Level |
|---|---|
| 0–1 | LOW |
| 2–3 | MEDIUM |
| 4–5 | HIGH |

Note: HIGH risk indicates that a transaction requires manual review. It does not confirm fraud.

## Project Structure

- `src/` - Java source files.
- `data/` - Sample transaction data.
- `output/` - Sample program output.
- `README.md` - Project documentation.

## How to Run

1. Clone or download this repository.
2. Open the project in Eclipse, Spring Tool Suite, or VS Code.
3. Make sure Java is installed.
4. Run `Main.java`.
5. The application reads transaction data from `data/transactions.csv`.
6. View the calculated risk scores and business summary.
7. Enter a transaction ID to search for a transaction.
8. Enter `exit` to close the application.

## Expected Business Summary

- Total Transactions: 8
- Successful Transactions: 4
- Failed Transactions: 3
- Pending Transactions: 1
- Successful Payment Value: ₹32,000
- Success Rate: 50%
- LOW Risk: 3
- MEDIUM Risk: 2
- HIGH Risk: 3

Highest-value transaction: TX108 (₹20,000)

High-risk review queue: TX102, TX105, TX108

## Author

Developed as part of the Campus to Corporate Industry Readiness Challenge.

## Organization

UNIQUE System Skills (INDIA) Pvt. Ltd.

Website: https://www.systemskills.in/

LinkedIn: https://www.linkedin.com/company/ussipl
