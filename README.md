Snell's Law Refraction & Critical Angle Ray Tracer

Student Name: Christine Angel B. Robillos
Course/Section: BSCpE - 1
Project Type: Java Console-Based Engineering Solver & Simulator
Subject: Computer Engineering

1. Project Overview

The Snell's Law Refraction & Critical Angle Ray Tracer is a Java-based engineering application that calculates and simulates the behavior of light as it travels from one medium to another.

The program applies Snell's Law to determine the angle of refraction, calculates the critical angle, and checks whether Total Internal Reflection (TIR) occurs.

This project demonstrates the application of Physics, Trigonometry, and Object-Oriented Programming (OOP) concepts in solving real-world engineering problems.

2. Project Objectives

- Apply Snell's Law to calculate the angle of refraction.
- Calculate the critical angle between two optical media.
- Determine whether Total Internal Reflection occurs.
- Simulate light behavior at different incident angles.
- Demonstrate Java Object-Oriented Programming concepts.

3. Engineering Formulas Used

Snell's Law:

n₁ sin θ₁ = n₂ sin θ₂

Angle of Refraction:

θ₂ = sin⁻¹((n₁ sin θ₁) / n₂)

Critical Angle:

θc = sin⁻¹(n₂ / n₁)

Total Internal Reflection Condition:

TIR occurs when:

- Light travels from a higher refractive index to a lower refractive index (n₁ > n₂).
- The incident angle is greater than the critical angle.

4. Main Features

1. Refractive Index Input – Allows users to enter the refractive indices of two different media.
2. Refraction Angle Calculator – Calculates the angle of refraction using Snell's Law.
3. Critical Angle Calculator – Determines the critical angle when applicable.
4. Total Internal Reflection Checker – Checks whether total internal reflection occurs.
5. Refraction Simulation – Tests multiple incident angles using arrays and loops.
6. Medium Information Display – Displays the refractive indices and their ratio.

5. Object-Oriented Programming Implementation

The project applies the following OOP concepts:

- Encapsulation: Uses private attributes to protect the refractive indices.
- Constructors: Includes default and parameterized constructors.
- Mutators (Setters): Validates refractive index inputs.
- Accessors (Getters): Retrieves the stored refractive indices.
- Behavioral Methods: Performs engineering calculations and simulations.
- Multi-Class Separation: Separates the calculation class from the main driver class.

6. Project Structure

SnellsLawProject/
│
├── Main.java
│
└── SnellsLawRayTracer.java

- Main.java – Handles user interaction, menu selection, and console output.
- SnellsLawRayTracer.java – Contains the engineering calculations, validation, and simulation methods.

7. Technologies Used

- Programming Language: Java
- Java Development Kit (JDK)
- Java Scanner Class
- Mathematical Library (Math)
- Object-Oriented Programming

8. How to Run the Program

1. Open your Java IDE (NetBeans, IntelliJ IDEA, or VS Code).
2. Create a new Java project.
3. Add "Main.java" and "SnellsLawRayTracer.java".
4. Make sure both files are in the same package.
5. Run "Main.java".
6. Select an option from the console menu.
7. Enter the required refractive indices and incident angles.

9. Expected Output

The program displays:

- Refractive indices of both media.
- Calculated angle of refraction.
- Critical angle when applicable.
- Total Internal Reflection status.
- A formatted simulation table showing different incident angles and their corresponding results.

10. Conclusion

The Snell's Law Refraction & Critical Angle Ray Tracer demonstrates how mathematical and physical principles can be implemented through Java programming. Through the use of Object-Oriented Programming, the application provides an organized and interactive way to calculate and simulate light refraction and total internal reflection.

This project strengthens the understanding of engineering concepts while developing practical Java programming skills.
