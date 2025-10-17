# Banking System — Façade Pattern

This project implements a simplified bank management system and demonstrates the use of the Façade design pattern to provide a single, easy-to-use interface that coordinates multiple subsystems (account management and transaction handling).

Overview
--------
The banking system consists of different parts that perform distinct responsibilities. To make the system easier to use (and to hide the internal complexity from clients), a Façade combines those parts into a single interface.

What I implemented
------------------
- A basic banking system with subsystems for account management and transactions.
- A Façade layer that exposes a simplified interface to clients so they can create accounts, deposit and withdraw money without dealing with subsystems directly.
- Account creation: the client provides a name and initial balance. The system assigns a unique account number and a PIN code.
- Transactions (deposit/withdraw): the client provides an account number, the PIN, and an amount. The system validates the PIN, checks for sufficient funds (for withdrawals), and ensures the amount is non-negative before performing the operation and updating the account.

Usage flow
----------
1. Client opens an account by providing name and starting balance. The system returns a unique account number and PIN.
2. For deposits or withdrawals, the client supplies:
   - account number
   - PIN
   - amount to deposit/withdraw
3. The system validates the inputs (PIN correctness, non-negative amount, and sufficient funds on withdrawals) and performs the transaction, updating the account.

Limitations & Notes
-------------------
- This is an exercise-level implementation and simplifies many real-world banking concerns. For example, it does not model the bank's overall cash reserves, concurrency issues, audit trails, interest computation, or advanced security measures.
- Error handling is intentionally minimal and focuses on the validation required for the exercise.

Why the Façade pattern?
-----------------------
The Façade pattern hides the complexity of several subsystems and provides a single entry point for clients. In this project, the Façade coordinates account creation, authentication, and transaction validation so clients only interact with one interface instead of many controllers.

How to build and run
--------------------
This is a Java/Gradle project. On Windows you can build with the included Gradle wrapper:

1. Open a terminal in the project root.
2. Build the project:

   ./gradlew.bat build

3. Run the project (depending on the project entry point). The sample `Main` class is located under `src/main/java/de/tum/in/ase/eist/Main.java`.

Branch and remote
-----------------
I will push this README on a new branch named `faccade-patern` (note: branch name preserves the original misspelling). If you prefer a different branch name (for example `façade-pattern` or `facade-pattern`), tell me and I will update it.

Contact / Next steps
--------------------
- If you'd like, I can also add unit tests for core subsystems (account creation, authentication, deposit/withdraw) and a small CLI example showing typical calls to the Façade.
- I can also correct the spelling in the branch name if you prefer.

---
Generated on: October 17, 2025
