# Learning_java

A small Java learning workspace that currently includes a **console-based Bank System** mini project. The goal of this repository is to practice core Java concepts (OOP, collections, and basic I/O) by building simple projects.

Repository: https://github.com/am16ir/Learning_java

## Project: Bank System (CLI)
A menu-driven terminal application that simulates basic banking operations.

### Features
- **Create accounts**
  - Supports **Saving** and **Credit** account types.
- **Deposit** to an account
- **Withdraw** from an account
  - Rules depend on account type.
- **Transfer** between accounts
  - Includes a **1% transfer fee** charged to the sender.
- **Print all accounts**
  - Shows account number, holder name, and current balance.
- **Transaction history** per account
  - Records **DEPOSIT**, **WITHDRAW**, and **TRANSFER** with timestamps.

### Account types & rules
- **SavingAccount**
  - Withdrawal is limited (cannot withdraw more than **10% of the current balance** per withdrawal as implemented).
  - Has a monthly fee calculation method (not currently triggered by the CLI menu).
- **CreditAccount**
  - Allows negative balance up to a limit (cannot go below **-2000**).
  - Has a monthly fee calculation method (not currently triggered by the CLI menu).

## Getting started

### Prerequisites
- Java JDK (recommended: latest LTS)
- (Optional) IDE: IntelliJ IDEA / Eclipse

### Clone
```bash
git clone https://github.com/am16ir/Learning_java.git
cd Learning_java
```

### Build and run
```bash
javac Main.java
java Main
```

## Notes
- This repository may grow to include multiple small projects over time.
- If you add folders/projects later, consider including a short README inside each folder with project-specific instructions.

## License
No license has been specified yet.
