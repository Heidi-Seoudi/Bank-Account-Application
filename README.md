# Enhanced Bank Account Application

A console-based Java application that simulates basic banking operations
such as creating accounts from a file, depositing, withdrawing,
transferring funds, and displaying account information for Checking and
Savings accounts.

------------------------------------------------------------------------

## 📌 Features

-   Read initial account data from a CSV file
-   Support for two account types:
    -   **Savings Account**
    -   **Checking Account**
-   Automatically generate unique account numbers
-   Perform core banking operations:
    -   Deposit
    -   Withdraw
    -   Transfer between accounts
    -   Display account information
-   Apply different interest rates based on account type
-   Basic security features:
    -   Debit card PIN for Checking accounts
    -   Safety deposit box PIN for Savings accounts

------------------------------------------------------------------------

## 🗂 Project Structure

    enhancedBankAccountApp/
    │
    ├── controller/
    │   └── BankAccountApp.java
    │
    ├── model/
    │   ├── Account.java
    │   ├── Checking.java
    │   ├── Savings.java
    │   └── IBaseRate.java
    │
    └── view/
        └── BankAccountDataInput.java

------------------------------------------------------------------------

## 📄 Input File Format

The application reads account data from a CSV file named:

    NewBankAccounts.csv

Each line in the file must follow this format:

    FullName,SSN,AccountType,InitialDeposit

### Example

    John Doe,123456789,Savings,1500
    Jane Smith,987654321,Checking,2000

------------------------------------------------------------------------

## ▶️ How to Run

1.  Clone or download the project.
2.  Place `NewBankAccounts.csv` in the project root directory.
3.  Compile the project:

``` bash
javac enhancedBankAccountApp/**/*.java
```

4.  Run the application:

``` bash
java enhancedBankAccountApp.controller.BankAccountApp
```

------------------------------------------------------------------------

## 🧭 Program Menu

    Pick an action from the following menu:
    1. Deposit
    2. Withdrawal
    3. Transfer
    4. Show account information
    0. Quit

------------------------------------------------------------------------

## 🏦 Account Types

### Savings Account

-   Account number starts with `1`
-   Includes safety deposit box ID and PIN
-   Interest Rate: Base Rate - 0.25

### Checking Account

-   Account number starts with `2`
-   Includes debit card number and PIN
-   Interest Rate: Base Rate \* 0.15

------------------------------------------------------------------------

## 🔐 Security Notes

-   Transfers only succeed if the sender has sufficient balance.
-   Debit card number is only accessible with the correct PIN.
-   Safety deposit box information is protected by PIN.

------------------------------------------------------------------------

## 🛠 Technologies Used

-   Java
-   Standard Java Libraries
