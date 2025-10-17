# Adapter Pattern — Thermometer Example

This Java project demonstrates the Adapter design pattern using a simple temperature/thermometer example. The goal is to show how to adapt one interface (Celsius-based thermometer) to another (Fahrenheit-based client) without changing existing code.

## Repository structure

- `build.gradle` — Gradle build script used to compile and run the project.
- `gradlew`, `gradlew.bat`, `gradle/` — Gradle wrapper files to build the project without requiring Gradle preinstalled.
- `src/de/tum/in/ase/eist/` — Java source files:
  - `ThermoInterface.java` — The target interface that clients expect. It defines how clients query the thermometer.
  - `CelsiusThermo.java` — A concrete thermometer implementation that reports temperatures in Celsius.
  - `FahrenheitThermo.java` — A concrete thermometer implementation that reports temperatures in Fahrenheit.
  - `ThermoAdapter.java` — The Adapter that converts between Celsius and Fahrenheit (or vice versa) so two incompatible interfaces can work together.
  - `TemperatureCurve.java` — A small driver/demo class that shows how to use the thermometers and the adapter.

> Note: The package path is `de.tum.in.ase.eist`.

## What the program demonstrates

This project demonstrates the Adapter pattern in a compact form. The Adapter pattern is used to make two incompatible interfaces work together. In this example:

- A client expects to use a thermometer via the `ThermoInterface` contract.
- There are two existing thermometer implementations: one returning Celsius, another returning Fahrenheit.
- `ThermoAdapter` adapts one implementation so it can be used where the other interface is expected.

The README below explains each class in detail and the responsibilities.

## Class-by-class explanation

### ThermoInterface

This interface defines the methods a thermometer should provide to the rest of the application. Typical responsibilities:
- Query the current temperature.
- Possibly expose units or conversion helpers.

Design notes:
- Keep this interface minimal. The Adapter's job is to map between this interface and any incompatible concrete implementations.

### CelsiusThermo

A concrete thermometer that reports temperatures in Celsius. Typical behavior:
- Implements `ThermoInterface`.
- Returns a temperature value interpreted as degrees Celsius.

Implementation notes:
- The class is likely implemented to simulate or return a temperature value (e.g., from an internal data structure or simple computation).
- No conversion logic here — it is a source of truth in Celsius.

### FahrenheitThermo

A concrete thermometer that reports temperatures in Fahrenheit. Typical behavior:
- Possibly implements a different interface or provides a different method name/units than `ThermoInterface`.
- Returns temperature values in Fahrenheit.

Problem addressed by the Adapter:
- If the rest of the code expects `ThermoInterface` (Celsius), a Fahrenheit-only thermometer cannot be used directly without conversion.

### ThermoAdapter

The Adapter's responsibility is to translate calls between `ThermoInterface` and the Fahrenheit thermometer (or vice versa). Typical duties:
- Hold a reference to an adaptee object (for example an instance of `FahrenheitThermo`).
- Convert returned values from Fahrenheit to Celsius (and/or take Celsius input and convert to Fahrenheit where needed).
- Present the expected method signatures, delegating to the adaptee and applying conversion logic.

Conversion formulas used:
- Celsius to Fahrenheit: F = C * 9/5 + 32
- Fahrenheit to Celsius: C = (F - 32) * 5/9

Edge cases and design choices:
- Choose whether conversions should be rounded or stay as doubles.
- Decide how to handle invalid values or sensor errors — typically by throwing exceptions or returning NaN.

### TemperatureCurve

A small driver class that demonstrates creating objects, using the adapter, and printing or plotting a temperature curve. Typical responsibilities:
- Instantiate a `CelsiusThermo` and/or `FahrenheitThermo`.
- Wrap the Fahrenheit thermometer in a `ThermoAdapter` so it can be used like a Celsius thermometer.
- Show sample output comparing raw and adapted values.

## How to run

This project uses Gradle. If you have the Gradle wrapper (`gradlew`) available in the repository you can run the project without installing Gradle globally.

On Windows PowerShell, from the project root run:

```
./gradlew build
./gradlew run
```

If `run` is not configured, you can compile and run the main class directly:

```
./gradlew build
java -cp build/libs/<artifact-name>.jar de.tum.in.ase.eist.TemperatureCurve
```

Replace `<artifact-name>.jar` with the jar name produced by your Gradle build (check `build/libs`).

## Notes on testing and extension

- You can add unit tests (JUnit) that verify the adapter's conversion logic for several values including freezing point (0C/32F), boiling point (100C/212F), and negative temperatures.
- Consider adding edge case tests for sensor errors or rounding behavior.
- If you add more thermometer types, consider providing a generic adapter factory to centralize adaptation logic.

