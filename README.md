# CODSOFT Task 3 - ATM Interface

## Description
A Java OOP simulation of an ATM machine with a full banking interface.

## Features
- PIN authentication (3 attempts before lockout)
- Check account balance
- Deposit money (max Rs.1,00,000 per transaction)
- Withdraw money (multiples of Rs.100 | max Rs.20,000 per transaction)
- Transaction history (last 10 transactions)
- Input validation with clear error messages

## Classes
| Class | Responsibility |
|-------|---------------|
| BankAccount | Stores balance, validates transactions, maintains history |
| ATM | Handles UI, authentication, user interaction |
| ATMInterface | Main entry point |

## How to Run
```bash
javac ATMInterface.java
java ATMInterface
```

> Demo PIN: **1234** | Starting Balance: **Rs.25,000**

## Technologies
- Java (Core / OOP)
- java.util.Scanner
- java.util.ArrayList

---
*CODSOFT Java Programming Internship*
