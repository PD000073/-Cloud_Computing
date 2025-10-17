# Database Recovery and Sharding — Project Documentation

This repository contains a small teaching project demonstrating two related concepts:

- A simple file-backed key-value store with logged operations and undo/redo semantics (`kv_store.py`).
- A sharded (partitioned) key/value dataset with simple replication and recovery logic (`sharding.py`).

Below you'll find a thorough explanation of what each file does, how the code is organized, how to run it, and recommended next steps.

## Repository layout

- `kv_store.py` — Core logic for generating, logging and applying operations (set, delete, add, subtract, multiply, divide). Also contains functions for creating undo/redo logs and applying them to recover the store state.
- `sharding.py` — Demonstrates a simple sharded storage of book titles across 10 pickledb nodes, with logic to create replicates, empty nodes, check remaining data, and recover emptied nodes.
- `books.json` — Sample dataset used by `sharding.py` to populate the sharded stores.
- `database_node_*.db` — PickleDB files used by `sharding.py` (created/used at runtime).
- `requirements.txt` — Python dependencies (currently `pickleDB`).

## High-level goals implemented

- Demonstrate logging operations and replaying them (redo log).
- Generate an undo log to reverse operations and verify that after applying undo then redo logs the store returns to the expected state.
- Implement a simple sharding strategy (hashing based on first character) to partition keys across 10 storage nodes.
- Create in-memory replicates of each node and use these replicates to recover nodes after they were emptied.

## Detailed file descriptions

### `kv_store.py`

Purpose:
- Provide helper functions for generating random operations, logging them to a file, applying them to an in-memory key-value store, creating undo logs from a sequence of operations, and replaying logs to reconstruct state.

Important functions and behavior:

- `random_key_value(key=None, l=8)` — Returns a `(key, value)` tuple. If `key` is None, a random 5-letter key is generated. Value is a numeric string of length `l`.

- `generate_random_operations(n)` — Produces a list of `n` operations. Each operation is a dict with an `action` and a `key`, and, where appropriate, a `value`.

- `log_and_apply_operations(operation_list, store, log_file)` — Appends the JSON-serialized `operation_list` to `log_file` and applies each operation to `store` via `apply_operation`.

- `apply_log(file_name, store)` — Reads each line (JSON array of operations) and applies every operation to `store`.

- `convert_string_to_number(num)` — Helper to convert stored string numbers back to `float` for arithmetic.

- `apply_operation(operation, store)` — Applies a single operation. Supported actions: `set`, `delete`, `add`, `subtract`, `multiply`, `divide`.
  - `set`: stores the numeric value (converted to a string) at `key`.
  - `delete`: removes `key` from store.
  - arithmetic ops: ensure a missing key is treated as `0`, convert operands to float, compute result, store as string. Division by zero yields 0 (current behavior, might be changed).

- `main(initial_kv_store, operation_list_list, undo_operation_list_list, redo_log_file, undo_log_file)` — Coordinates:
  1. Applies each operation list and logs them to `redo_log_file`.
  2. Builds undo operations by reversing the original operations (taking into account whether keys existed in the initial store).
  3. Writes the undo log to `undo_log_file`.
  4. Applies undo log to the store, then reapplies redo log, and returns the final store state and a comparison snapshot.

Notes and assumptions:
- Numeric values are represented as strings in the store to keep persistence simple; arithmetic converts them to `float` temporarily.
- When a mathematical operation targets a missing key, the key is implicitly treated as `0` before operation.
- The `divide` operation currently handles division-by-zero by returning `0` (silent handling). This is a design choice for this demo but should be revisited in production code.

### `sharding.py`

Purpose:
- Demonstrate sharding of keys (here: book titles) across a fixed number of nodes (`num_nodes = 10`) with a simple deterministic hash based on the first character. It also shows creating an in-memory replicate (snapshot) of each node and using that snapshot to recover emptied nodes.

Important classes and functions:

- `ShardedDatabase` — Encapsulates a set of `pickledb` nodes and helper methods.
  - `__init__`: Loads 10 `pickledb` files `database_node_{i}.db` and calls `store_books()` to populate them.
  - `hash_key(book)`: Maps the first character of the book title to a node index [0..9]. Non-alpha first chars map to node 9.
  - `store_books()`: Iterates `books` (loaded from `books.json`) and stores each title in the assigned node with the node index as value, then dumps the DB.
  - `check_if_book_exists(book_name)`: Checks the right node and prints the result.
  - `empty_node(node_index)` / `empty_nodes(nodes_to_empty)`: Remove all keys from a node and persist the empty state.
  - `doesDBContainKey(key)` / `doesDBContainKeys(keys)`: Helpers to test existence in the appropriate nodes.
  - `empty_nodes_check_remaining(nodes_to_empty)`: Collects keys that will be deleted and keys that should remain, empties the specified nodes, and asserts the final distribution is correct (throws an exception on mismatch).
  - `create_replicates()`: Builds `self.replicate_nodes` — a dictionary snapshot of every node's keys/values so recovery is possible later.
  - `recover_node(node_index)` / `recover_nodes(nodes_to_recover)`: Restore keys from `replicate_nodes` into the specified node files and dump to disk.

How this demonstrates recovery:
- Before emptying nodes, `create_replicates()` stores an in-memory copy of each node's key space.
- After emptying nodes (to simulate node failure or data loss), calling `recover_nodes()` copies the saved snapshot back into the node files and persists them.

Notes and assumptions:
- This is a teaching/demo approach — the replicates are kept in memory and not distributed. In production you'd store replicas on other nodes or an external durable store.
- The hash function is intentionally simple (first letter) so the partitioning is easy to reason about.

## How to run

Prerequisites:

1. Python 3.8+ (tested on 3.8–3.11)
2. Install dependencies in this repository:

```powershell
python -m pip install -r requirements.txt
```

Run the sharding demo (it will create or use `database_node_*.db` in the working directory):

```powershell
python sharding.py
```

This will:
- Load `books.json` and distribute book titles across `database_node_0.db`..`database_node_9.db` according to `hash_key`.
- Create in-memory replicates via `create_replicates()`.
- Attempt to empty nodes `[3,4]`, verify remaining/deleted keys, then recover those nodes from replicates and print their contents.

Run kv store operations (example usage):

1. Open a Python REPL or create a small script to import and call functions in `kv_store.py`.
2. Example script (run as `python -c "from kv_store import generate_random_operations, main; ..."` or create a small wrapper file):

```python
from kv_store import generate_random_operations, main

initial_store = {"x": "10"}
ops = [generate_random_operations(3)]  # list of operation lists expected by main
undo_lists = []
redo_log = "logs/redo.log"
undo_log = "logs/undo.log"

final_store, comparison_store = main(initial_store, ops, undo_lists, redo_log, undo_log)
print(final_store)
```

Note: `kv_store.py` contains helper functions but does not provide a single CLI entrypoint; the snippet above shows how to call the `main` function programmatically.

## Example: create branch and push (what I attempted)

You asked for the repository to be uploaded to your remote GitHub and for a new branch to be created named:

```
Database Recovery and Sharding
```

I created a `README.md` file in the repository and attempted to create and push a local branch with that exact name. If you want to do this locally or push from your machine, use these commands in PowerShell (run from the repository root):

```powershell
git checkout -b "Database Recovery and Sharding"
git add README.md
git commit -m "Add comprehensive README for Database Recovery and Sharding"
git push -u origin "Database Recovery and Sharding"
```

Notes about pushing:
- The final `git push` may fail if your local repository doesn't have a remote named `origin` set, or if authentication is required (GitHub username/password, PAT, or SSH key). If push fails, you can add a remote or authenticate and retry.


## Testing and verification

- After running `sharding.py` you should see the selected nodes emptied and then recovered; check the `database_node_*.db` files (they are small text files used by pickledb) to verify contents.
- For `kv_store.py`, create a small script that calls `main()` with a known initial store and a set of deterministic operations and then verify the final state equals expectations.

