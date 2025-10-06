Design Patterns Practice – Singleton Pattern


Description

In this practice, we learn to identify and build programs using design patterns.

The use of patterns is fundamental in creating extensible and reusable software.

The Java language, as well as all major software frameworks, are built according to the most important software design patterns.

-- Levels Overview

| Level   | Pattern           | Description                                                                 |
|---------|-------------------|-----------------------------------------------------------------------------|
| Level 1 | Singleton          | Implement an `Undo` command simulator using the Singleton pattern          |
| Level 2 | Abstract Factory   | Build an international address and phone manager using Abstract Factory    |
| Level 3 | Command            | Design a parking system for 4 vehicles using the Command pattern           |

---

------------------------------------------------- Level 1 – Singleton Pattern------------------------------------------------------------------------

-----Objective

Create a class that replicates the behavior of the `Undo` command. This class will be used by a `Main` class that allows user interaction via console.

-----Requirements

- The `Undo` class must store the last commands entered.
- It must allow adding, removing, and listing commands (similar to the `history` command in Linux).
- The `Undo` class must strictly implement the **Singleton** pattern.

-----Example Console Output

Choose an option:
- Add command
- Undo last command
- Show history
- Exit


---

 Level 2 – Abstract Factory Pattern

-----Objective

Create a small manager for international addresses and phone numbers.

-----Requirements


- The application must allow adding addresses and international phone numbers to an agenda.

- Considering the different formats across countries, implement the agenda, addresses, and phone numbers using the **Abstract Factory** pattern.


-----Example Use Case

- Add a contact with a US address and phone number.
- Add another contact with a Japanese address and phone number.
- Each format is handled by its respective factory implementation.

---

Level 3 – Command Pattern

-----Objective

Design a parking system for 4 types of vehicles: a car, a bicycle, a plane, and a boat.

-----Requirements

- Demonstrate how the **Command** pattern works by implementing the methods:
  - `start()`
  - `accelerate()`
  - `brake()`
- Each vehicle must respond to these commands independently.

-----Example Vehicles

| Vehicle   | Command Methods Implemented |
|-----------|-----------------------------|
| Car       | start, accelerate, brake    |
| Bicycle   | start, accelerate, brake    |
| Plane     | start, accelerate, brake    |
| Boat      | start, accelerate, brake    |

---




