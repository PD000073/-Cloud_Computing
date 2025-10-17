# Simple Logging Scheme for Database Recovery

This repository contains a small Python demonstration of a simple logging scheme for database recovery using undo and redo logs. The program implements a minimal in-memory key-value store (`KVStore`) and a `Logger` helper that generates an undo log from a list of operations, writes logs to files, and applies logs to the store.

This README explains the project's files, the program flow, the algorithms used for undo/redo generation and application, how to run the program, and notes on limitations and possible improvements.

## Repository files

- `solution.py` - The main Python script. Implements `KVStore`, `Logger`, and a `main()` function that demonstrates generating and applying undo/redo logs.
- `undo_log.log` - Example undo log produced by the program (each line is a JSON-encoded operation).
- `redo_log.log` - Example redo log produced by the program (each line is a JSON-encoded operation).

## Purpose and high-level description

The goal is to demonstrate a simple scheme commonly used in database recovery:

- Record a sequence of operations (the redo log) that transform an initial database state into a new state.
- Generate an undo log (reverse operations) that can revert the database to its previous state if needed.
- Apply undo/redo logs to the in-memory store to illustrate how logs can be used for recovery.

This example operates on a tiny in-memory key-value store rather than a full database to keep the demonstration focused and easy to follow.

## Key components and behavior

### KVStore

Located in `solution.py` as class `KVStore`.

- Constructor takes an `initial_state` (a dictionary) and copies it to `self.state`.
- `apply_operation(operation)` applies a single operation to the store. Supported operations:
  - `{"action": "set", "key": <k>, "value": <v>}` sets `state[k] = v`.
  - `{"action": "delete", "key": <k>}` removes `k` from the state (no error if absent).
- `compare_states(other_state)` returns boolean equality between the current state and `other_state`.

This is intentionally small and synchronous. It models the minimum API needed for demonstrating log application.

### Logger

Located in `solution.py` as class `Logger` with static methods.

- `generate_undo_log(operations, initial_state) -> undo_operations`:
  - Walks the list of `operations` in reverse.
  - For each operation it decides the inverse operation to revert the effect relative to `initial_state`.
  - If an operation was `set` and the key existed in the initial state, the undo will `set` the key back to the original value.
  - If an operation was `delete` and the key existed in the initial state, the undo will `set` the key back to the original value.
  - If an operation was `set` and the key did not exist in the initial state, the undo will be a `delete` for that key.

  The method returns a list of undo operations (in the order they should be applied to revert the store).

- `write_undo_log(file_name, undo_operations)` writes each operation in `undo_operations` as a JSON line to `file_name`.

- `apply_log(file_name, store: KVStore)` reads a JSON log file line-by-line and applies each operation to the provided `KVStore` instance.

Note: The methods are generic and used for both undo and redo logs (the naming is historical in the script).

## `main()` flow (what the program actually does)

1. Define an `initial_kv_store` dictionary representing the starting state.
2. Define a list of `operations` that are intended to be applied to the store. This list represents the redo log (the forward operations) in the demonstration.
3. Create a `KVStore` instance with the `initial_kv_store`.
4. Apply every operation from `operations` to the `KVStore` instance; now the store is in the post-operations state.
5. Generate an undo log from `operations` using the initial state and write it to `undo_log.log`.
6. Apply the undo log to the `KVStore` to revert the changes.
7. Write the redo log to `redo_log.log` (the program reuses the same helper that writes logs) and apply it again.
8. Compare the final state with the state captured right after the first application of `operations` to assert correctness.

The demonstration prints the state at several points so you can see the effect of applying undo and redo logs.

## Example data (from the script)

Initial state:

```
{"name": "John", "age": 25, "city": "New York", "salary": 50000, "status": "active"}
```

Operations (example redo log entries):

```
[{"action": "delete", "key": "status"},
 {"action": "delete", "key": "salary"},
 {"action": "delete", "key": "city"},
 {"action": "set", "key": "name", "value": "Mark"},
 {"action": "set", "key": "age", "value": 28},
 {"action": "set", "key": "country", "value": "USA"},
 ...]
```

From this the generated undo log will contain the inverse operations (in the correct order) that restore the keys and values deleted/modified in the initial state.

## How logs are encoded

- Each log file (`undo_log.log`, `redo_log.log`) contains one JSON operation per line. This format is easy to stream and apply incrementally.
- The script uses `json.dumps()`/`json.loads()` to write and read the logs.

## How to run

1. Make sure you have Python 3 installed.
2. From the repository root run:

```powershell
python solution.py
```

This will print the initial state, the operations, the store after applying operations, the store after undo, the store after redo, and a final comparison result. There are no external dependencies beyond the Python standard library.

## Expected output (summary)

- The program will print the operations and intermediate store states. If the implementation and logs are consistent, it should print either a success message indicating the final state matches the expected state or an error message if they differ.

## Limitations and notes

- This is an educational, single-threaded, in-memory example. Real database recovery systems must handle concurrency, durability (WAL on disk with fsync), crash-consistency semantics, transactions with atomicity/isolation, partial writes, log sequence numbers (LSNs), checkpoints, and more.
- The undo-generation logic here is simplistic: it only consults the initial snapshot to determine inverse operations. In real systems, the undo record is usually generated transaction-by-transaction (per-update before-image), and redo records contain after-images.
- There is no explicit transaction or commit/abort model in this script. Implementing transactions would require grouping operations per transaction and producing per-transaction undo/redo records.
