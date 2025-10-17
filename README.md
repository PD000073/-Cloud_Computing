# L06P01-Unit-Testing-Exercise

This Java project is a small example used for teaching basic object-oriented design and unit testing with JUnit 5.

The repository contains a few model classes representing people and courses, plus unit tests that demonstrate how to test behavior such as attendee counting and URL handling.

---

## What I implemented / What this project contains

Files and their purpose (detailed explanation):

- `src/de/tum/in/ase/eist/Person.java`
  - An abstract base class representing a person with `firstName`, `lastName`, and `birthDate` fields.
  - Provides getters/setters and an abstract method `printPersonalInformation()` which concrete subclasses implement to print their details.

- `src/de/tum/in/ase/eist/Student.java`
  - Extends `Person`.
  - Adds `majorSubject`, `minorSubject`, a list of `courses`, and an `studentId` field.
  - Implements `printPersonalInformation()` to print student details.
  - This is a simple POJO used in tests to represent attendees.

- `src/de/tum/in/ase/eist/Lecturer.java`
  - Extends `Person` and adds an `employeeId` and list of `courses`.
  - Implements `printPersonalInformation()` to print lecturer details.

- `src/de/tum/in/ase/eist/Course.java`
  - Represents a course with a `title`, `lecturer`, `dates` (list of `Date`) and `attendees` (list of `Student`).
  - Key behaviors:
    - `getTitle()` / `setTitle()` — basic accessor/mutator for title.
    - `addAttendee(Student)` — adds a student if not already present.
    - `setAttendees(List<Student>)` and `getNumberOfAttendees()` — returns the current attendee count.
  - The `attendees` list is initialized to an empty list, so calling `getNumberOfAttendees()` on a fresh course returns `0`.

- `src/de/tum/in/ase/eist/OnlineCourse.java`
  - Subclass of `Course` with an additional `URL` field `url`.
  - `setUrl(String)` accepts a `String` and converts it to a `java.net.URL`, throwing `MalformedURLException` for invalid input.

- `src/de/tum/in/ase/eist/OnSiteCourse.java`
  - Subclass of `Course` with an `java.awt.Point` `location` field.
  - Set/get accessors for the location.


## Tests (what they cover)

- `test/de/tum/in/ase/eist/CourseTest.java`
  - `testGetCourseTitle()` verifies the course title is returned correctly.
  - `testThreeAttendees()` verifies `setAttendees(...)` followed by `getNumberOfAttendees()` returns the correct count (3 in the test).
  - `testNoAttendees()` verifies a newly created course with no attendees has `0` attendees.

- `test/de/tum/in/ase/eist/OnlineCourseTest.java`
  - `testSetOnlineCourseUrlWithValidUrl()` verifies that providing a valid URL string stores a `URL` object successfully.
  - `testSetOnlineCourseUrlWithInvalidUrl()` verifies that an invalid URL string causes `MalformedURLException` to be thrown.

These tests use JUnit 5 (jupiter) as configured in `build.gradle`.


## Build & Run tests

This project uses Gradle. The `build.gradle` is configured to use Java 17 and JUnit Jupiter 5.8.2.

From the repository root you can run (PowerShell / Windows):

```powershell
./gradlew test
```

Or (Windows) using the wrapper batch:

```powershell
.\gradlew.bat test
```

If you prefer to run with an installed Gradle, you can run `gradle test`.

The tests will run on the JUnit Platform as configured in `build.gradle`.


