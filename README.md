# Book Project 

This small Java project demonstrates a simple `Book` class and accompanying JUnit 5 tests.

## Project overview

- Language: Java 17
- Build tool: Gradle
- Testing framework: JUnit 5 (Jupiter)

The repository contains a minimal implementation of a `Book` model with a couple of accessor methods and unit tests that verify its behavior.

## Files in this repository

- `src/de/tum/in/ase/eist/Book.java` — Implementation of the `Book` class.
- `test/de/tum/in/ase/eist/BookTest.java` — JUnit 5 test cases for the `Book` class.
- `build.gradle` — Gradle build script configured to use Java 17 and JUnit 5.

## What the code does (detailed)

### Book.java

The `Book` class models a book with three fields:

- `title` (String) — the book's title.
- `author` (String) — the book's author.
- `pages` (String[]) — an array of page contents. The number of pages is the length of this array.

Public API (methods):

- `public Book(String title, String author, String[] pages)` — constructor that sets the three fields.
- `public String getTitle()` — returns the title.
- `public String getAuthor()` — returns the author.
- `public int getPageCount()` — returns the number of pages (i.e., `pages.length`).

Notes on design:

- The class stores page content as an array of strings for simplicity.
- No defensive copying or null checks are implemented; callers are expected to pass valid values. This keeps the implementation minimal for the exercise.

### BookTest.java

The test class uses JUnit 5 (Jupiter) and contains four tests:

1. `testGetTitle()` — verifies that `getTitle()` returns the title passed to the constructor.
2. `testGetAuthor()` — verifies that `getAuthor()` returns the author passed to the constructor.
3. `testNoPages()` — constructs a `Book` with an empty `pages` array and asserts `getPageCount()` returns 0 (edge case: zero pages).
4. `testThreePages()` — constructs a `Book` with three page entries and asserts `getPageCount()` returns 3 (normal case).

These tests are concise and focus on correctness of the simple getters and the page count behavior.

## Build and run tests

Prerequisites:

- Java 17 (JDK)
- Git
- Gradle wrapper (the project includes `gradlew` and `gradlew.bat`)

To run the tests locally from the project root (Windows PowerShell):

```powershell
cd "c:\Users\241750\Cloud computing\EIST\eist25l06pb01-practice-go34gus"
./gradlew test
```

On first run, Gradle will download dependencies (including JUnit 5). The test report will be in `build/reports/tests/test/index.html`.

## Branching and contribution

This repository will include a branch named `JUnit5` containing this README and (optionally) other changes related to the JUnit 5 setup and tests.



## Contact / Notes

If a push fails due to authentication, run the following locally (replace the remote URL / token appropriately):

```powershell
# add or set the origin remote to your GitHub repo
git remote add origin https://github.com/PD000073/-Cloud_Computing.git
# create/reset branch
git checkout -B JUnit5
git add README.md
git commit -m "Add README with detailed explanation"
# push and set upstream
git push -u origin JUnit5
```


