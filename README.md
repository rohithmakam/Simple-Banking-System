# Simple Banking System in Java

This project is a **basic banking system** implemented in Java.  
It demonstrates the use of **OOP concepts (classes, records, encapsulation)** and **ArrayList** for managing customer accounts and transactions.

---

## 📌 Features
- Create a bank with a name.
- Add new customers with an initial deposit.
- Add transactions (credit or debit) for a customer.
- Print a simple bank statement showing all transactions.
- Uses Java **records** for `Customer`.

---

## 📂 Project Structure

- Bank.java → Manages customers and their transactions
- Customer.java → Record class to store customer details
- Main.java → Entry point to test the banking system

---

## 🚀 How to Run
1. Clone this repository:
   ```bash
   git clone <your-repo-url>

    Navigate to the project folder and compile:

javac *.java

Run the program:

    java Main

🖥️ Example Output

Bank{name='SBI', customers=[Customer[name=ROHITH, transactions=[5000.0]]]}
--------------------------------------------------
     BankName: SBI 
Customer Name: ROHITH 
Transactions :
₹   5000.00 (credit)
₹   -300.00 (debit)
₹  -2000.00 (debit)

📖 Concepts Covered

    Java Classes & Records

    Encapsulation

    ArrayList usage

    Basic input/output

    Simple OOP-based design

✨ Author

    Rohith
