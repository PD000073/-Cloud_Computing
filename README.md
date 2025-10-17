# Concurrency: A Multi-threaded Saga

This project demonstrates basic concurrency concepts in Java using a simple `BankAccount` class.
It contains a small test harness (`Main`) that stresses the account implementation with multiple threads
to show how race conditions and deadlocks can be prevented using explicit locking and a simple ordering strategy.

## Repository structure

- `src/de/tum/in/ase/eist/BankAccount.java` — The thread-safe bank account implementation.
- `src/de/tum/in/ase/eist/Main.java` — Small program that runs two tests: (1) race condition stress test, (2) deadlock test.
- `build.gradle` — Gradle build file (Java 17)

## What this program does

1. Race condition test
   - Creates a single `BankAccount` with an initial balance.
   - Spawns many thread pairs. Each deposit thread performs a large number of `deposit(1)` calls and each
     corresponding withdraw thread performs the same number of `withdraw(1)` calls.
   - If the deposit/withdraw operations are not properly synchronized, the final balance will deviate from the original
     balance due to lost updates (race conditions). The implementation uses explicit locking to avoid this.

2. Deadlock test
   - Creates two `BankAccount` instances and starts two threads which transfer money in opposite directions.
   - A naive implementation that locks each account's mutex in an arbitrary order can deadlock when two threads
     attempt to lock the accounts in reverse order simultaneously. This program prevents that by always acquiring locks
     in a consistent global order derived from a unique `accountId`.

## Implementation details and design decisions

BankAccount.java — key fields and methods:

- `private final ReentrantLock securityMutex;`
  - Each `BankAccount` has its own `ReentrantLock` used to protect the `balance` field and to coordinate transfers.

- `deposit(long amount)` and `withdraw(long amount)`
  - Both methods acquire `securityMutex` before updating `balance`, then release the lock in a `finally` block.
  - This prevents race conditions during concurrent modifications of `balance`.

- `secureTransfer(BankAccount destination, long amount, ReentrantLock firstMutex, ReentrantLock secondMutex)`
  - This private helper locks two mutexes in a specific order (firstMutex then secondMutex), performs the withdraw
    from the source account and deposit into destination, then unlocks in reverse order.
  - The method contains an `artificialSleep()` call between locking the two mutexes. This is intentional for testing
    — it increases the chance that two concurrently running threads interleave their locking attempts so the deadlock
    prevention strategy can be validated.

- `transfer(BankAccount destination, long amount)`
  - To avoid deadlocks, the method determines a consistent ordering between the two accounts and calls `secureTransfer`
    with the locks in that order. The ordering is based on the `accountId`, which is unique and assigned at construction.
  - By always acquiring locks in the same global order (lowest id first), cyclic waiting is prevented, which rules out deadlocks.

Notes about choices and safety:

- ReentrantLock is used instead of `synchronized` to make explicit locking and lock objects visible in the code.
- Both `deposit` and `withdraw` lock their own account's mutex. `secureTransfer` locks both accounts' mutexes, but then calls
  `withdraw` and `deposit` which will attempt to lock again. The current implementation uses the same `ReentrantLock` objects
  and the thread already holds the lock, so reentrant behavior is safe and expected.

## How to build and run (Windows PowerShell)

From the project root (where `gradlew.bat` and `build.gradle` are located):

```powershell
# Build the project
.\gradlew.bat build

# Run the program
.\gradlew.bat run --no-daemon -q --console=plain -Pexec.args=""
```

Or run the compiled classes directly using the `java` command (after `build`):

```powershell
java -cp build\classes\java\main de.tum.in.ase.eist.Main
```

Expected output (approximate):

- A section titled `=== Test for Race Condition:` showing the original and new balance. With correct synchronization, these should match.
- A section titled `=== Test for Deadlock:` that ends with the message:

```
Both threads have terminated, so it seems like the deadlock has been eliminated!
```

