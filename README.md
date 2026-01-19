# Vacation Planner Logic (JavaBasics_Task_36_V0.1)

## 📖 Description
This project simulates a vacation feasibility check. It focuses on the **Precedence of Logical Operators**, demonstrating how Java evaluates complex boolean expressions containing both `||` (OR) and `&&` (AND) without explicit parentheses.

The goal is to confirm that the program correctly prioritizes the conjunction (`&&`) over the disjunction (`||`).

## 📋 Requirements Compliance
Task 36:
**Determine if a vacation is possible based on travel conditions.**

**Requirements:**
- Declare three `boolean` variables: `toTheSea` (true), `hasPlaneTickets` (false), and `hasHotelRooms` (true).
- Create a `boolean` expression `vacationHappened` using the provided logic.
- Use operators without additional parentheses to demonstrate the built-in priority of `&&` over `||`.
- Output the value of `vacationHappened` to the screen.

## 🚀 Architectural Stack
- **Operator Precedence**: Implementation of standard Java logical hierarchy.
- **Boolean Algebra**: Strategic use of logical gates to represent real-world planning.
- **Clean Code Localization**: Codebase and documentation are fully localized in English.

## 🏗️ Implementation Details
- **Evaluation Order**: The program implicitly evaluates the plane/hotel combination before considering the sea destination.
- **Clean Code**: Adheres to naming conventions and technical documentation standards.
- **Transparent Logic**: Minimalist code structure to highlight the specific language feature being studied.

## 🛠 Features
* **Priority Demonstration**: Illustrates core language behavior without syntactic sugar.
* **Planning Automation**: A clear model for deciding travel based on resource availability.

## 📋 Expected result
```text
Did the vacation happen? true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_36_App.java # Main Entry Point & Vacation Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_36_App: Vacation Planner Logic.
 * Demonstrates the precedence of logical operators where AND (&&)
 * is evaluated before OR (||) without the use of extra parentheses.
 */
public class Task_36_App {
    public static void main(String[] args) {
        // Initial planning variables
        boolean toTheSea = true;
        boolean hasPlaneTickets = false;
        boolean hasHotelRooms = true;

        // Logical evaluation: vacationHappened = toTheSea || (hasPlaneTickets && hasHotelRooms)
        // Since && has higher precedence, the hotel/ticket check happens first.
        boolean vacationHappened = toTheSea || hasPlaneTickets && hasHotelRooms;

        // Output the final result to the console
        System.out.println("Did the vacation happen? " + vacationHappened);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
