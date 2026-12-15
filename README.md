# Java Programs

Java programs and exercises assigned in Java class. The repository contains source files only; compiled `.class` files and IDE/build files are excluded.

## Task descriptions

| File | Task / concept |
| --- | --- |
| `Construct.java` | Demonstrates constructor overloading with multiple parameter lists. |
| `EmpDemo.java` | Uses an employee package class to accept employee details and calculate salary. |
| `Employee.java` | Demonstrates method overloading for salary calculation and simple inheritance. |
| `employee/Employee.java` | Encapsulates employee details and calculates HRA, DA, and gross salary. |
| `empMultilevel.java` | Demonstrates multilevel inheritance using person, employee, and manager classes. |
| `ex.java` | Separates entered array values into even and odd numbers. |
| `ex2.java` | Finds the lowest and highest values in an integer array. |
| `excep.java` | Demonstrates a `finally` block while accessing an invalid array index. |
| `ExceptionEx.java` | Creates and handles a user-defined exception for invalid marks. |
| `Exercise.java` | Demonstrates inheritance, method overriding, encapsulation, and polymorphism for employees. |
| `ExInterface.java` | Implements fitness tracking and music playback using multiple interfaces. |
| `InterfaceEx.java` | Demonstrates multiple interfaces and default interface methods with a smartwatch. |
| `largest.java` | Reads an array and determines its largest element. |
| `Main.java` | Models credit-card, UPI, and net-banking payments using abstraction and interfaces. |
| `multilevelInheritence.java` | Demonstrates multilevel inheritance and runtime method overriding. |
| `multipleInheritence.java` | Demonstrates multiple inheritance through two interfaces. |
| `oddeven.java` | Counts the even and odd values in an integer array. |
| `randomgame.java` | Uses `while`, `break`, `continue`, and random numbers in a loop. |
| `searchele.java` | Searches for a value in an array using linear search. |
| `singleInherit.java` | Demonstrates single inheritance and runtime polymorphism. |
| `Student.java` | Accepts and displays the names and marks of two students. |
| `sumAvg.java` | Calculates the sum and average of values in an array. |
| `tryCatch.java` | Demonstrates multiple exception handlers and a `finally` block. |
| `tryEx.java` | Demonstrates an arithmetic exception caused by division by zero. |

## Source layout

Most exercises are in the repository root. `employee/Employee.java` is a packaged class used by `EmpDemo.java`.

## Compile examples

```bash
javac employee/Employee.java EmpDemo.java
java EmpDemo
```

For a root-level program, compile the corresponding `.java` file and run its class name.
