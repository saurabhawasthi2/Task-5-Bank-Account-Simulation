# 🏦 Bank Account Simulation

A small Java project that simulates basic bank account operations (create account, deposit, withdraw, check balance). This repository contains a simple console-based simulation suitable for learning OOP basics in Java.

## 📁 Project structure

- `src/Account.java` — Account class (balance, deposit, withdraw, getters/setters).
- `src/Main.java` — Entry point that demonstrates creating accounts and performing operations.
- `README.md` — (this file) project overview and run instructions.

## ✨ Features

- Create a bank account with a starting balance.
- Deposit money into the account.
- Withdraw money with simple checks (no overdraft allowed).
- Print account balance and simple transaction messages.

## 🔧 Requirements

- Java 8 or newer installed (JDK).

## ▶️ How to compile & run (Windows PowerShell)

Open a PowerShell terminal in the project root (where `src` is located) and run:

```powershell
javac -d out src\*.java
java -cp out Main
```

Notes:
- The `-d out` flag places .class files in an `out` folder. You can also compile and run from an IDE.

## 🧭 Example output

A sample run should show deposit/withdraw messages and current balances, for example:

```
Created account for Alice with balance: $100.00
Deposited $50.00 — new balance: $150.00
Withdrew $20.00 — new balance: $130.00
Final balance for Alice: $130.00
```

## 🛠️ Notes & assumptions

- This is a simple educational demo; no persistence, no concurrency handling, and no authentication.
- Edge cases like negative deposits are assumed to be handled with basic checks in `Account.java`.

## 🧪 Suggested improvements (next steps)

- Add unit tests for `Account` behaviors.
- Add CLI arguments to create accounts from command line or load test data.
- Add persistence (file or database) for accounts.

## 📜 License

This project can be used for learning and personal projects. Add a license file if you plan to share it publicly.

## 🙋 Contributors

- You — feel free to improve the simulation and open a pull request.

---
Happy coding! 🚀

