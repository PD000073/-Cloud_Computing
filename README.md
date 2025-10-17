Project: Chord Consistent Hashing — Book sharding example

Overview
--------
This small Python project demonstrates a toy implementation of sharding using the Chord consistent hashing idea. The program reads a list of book titles from `books.json`, hashes each title, and assigns it to a node in a fixed-size Chord ring simulated by the `ChordHash` class in `books.py`.

Repository contents
-------------------
- `books.py` — Python script implementing a minimal Chord-like hash ring and a simple FNV-1a hash function. It loads `books.json` and inserts each book title into the ring, then prints the node assignments.
- `books.json` — Sample data: an array of book titles (strings) under the `books` key.
- `requirements.txt` — The project's declared requirements.

What this program demonstrates (detailed)
---------------------------------------
1) Hash function (FNV-1a)
   - The file-level function `fnv1a_hash(key)` implements the 32-bit FNV-1a hash algorithm. It takes a Python string, encodes it to bytes, and iteratively mixes each byte into the hash state.
   - The `hash_key` method in the `ChordHash` class uses this function and reduces the resulting integer modulo the ring size to produce a position on the ring.

2) Chord-like ring representation
   - `ChordHash` represents the ring as an integer-sized space from `0` to `size-1`, with each integer treated as a node identifier.
   - `self.nodes` is a dictionary mapping node IDs to a Python `set` containing the keys (book titles) assigned to that node.
   - On initialization the constructor creates `size` nodes (0..size-1) by calling `add_node`.

3) Node management
   - `add_node(node_id)` inserts a node id into `self.nodes` and initializes its set. The current implementation raises an error if the node already exists.

4) Key placement (finding a successor)
   - `hash_key(key)` returns `fnv1a_hash(key) % self.size`.
   - `find_successor(key)` locates the node that should store the key: it computes the hashed position, finds all node ids strictly greater than that position, and returns the minimum of them (closest clockwise node). If no node has id > hashed position, it returns the minimum node id (wrap-around), which models the circular nature of the Chord ring.
   - `insert_key(key)` computes the successor node using `find_successor` and stores the key in that node's set, returning the node id where the key was stored.

5) Output
   - `print_ring()` prints the node IDs and the sets of keys assigned to each node. This gives a simple view of the key distribution across the ring.

How the code is organized (file-by-file)
--------------------------------------
- `books.py`
  - `fnv1a_hash(key)` — 32-bit FNV-1a hash implementation.
  - `ERROR_MESSAGE` — string constant used in `add_node` when a node exists.
  - `ChordHash` class with methods:
    - `__init__(self, size=8)` — creates `size` nodes by calling `add_node` for i in range(size).
    - `add_node(self, node_id)` — creates an entry in `self.nodes` mapping node -> set().
    - `hash_key(self, key)` — returns a ring index for a string key.
    - `find_successor(self, key)` — returns the node id that should store `key`.
    - `insert_key(self, key)` — inserts the key into the successor node's set and returns that node id.
    - `print_ring(self)` — helper to print node contents.
  - The script then reads `books.json`, creates a `ChordHash` with `size=8`, inserts every book's title into the ring, and prints the ring.

- `books.json` — simple JSON file with `{"books": [ ... ]}`. Use this file to experiment with different inputs or key distributions.

How to run
----------
Prerequisites: Python 3.7+ (the code uses only stdlib). To run locally:

1) (optional) Create a virtual environment and activate it.
2) Install requirements (the `requirements.txt` lists `json` which is part of the standard library, so installation isn't necessary but the file is kept for reproducibility):

   python -m pip install -r requirements.txt

3) Run the script:

   python books.py

You will see a printed view of the Chord ring and the book assignments.


Contact / Next steps
--------------------
If you want, I can:
 - Add unit tests (pytest) for the core methods.
 - Implement node join/leave and automatic key migration.
 - Replace the toy ring with a simulation of hashed node IDs and a larger identifier space.
