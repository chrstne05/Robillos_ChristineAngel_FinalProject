
# SNELL'S LAW REFRACTION & CRITICAL ANGLE RAY TRACER

Student Name: Christine Angel B. Robillos  
Course/Section: BSCpE - 1  
Project Type: Java Console-Based Engineering Solver and Simulator

---

## 1. PROJECT OVERVIEW

The Snell's Law Refraction & Critical Angle Ray Tracer is a Java-based engineering application that calculates and simulates the behavior of light as it travels from one medium to another.

The program uses Snell's Law to calculate the angle of refraction, determine the critical angle, and identify whether Total Internal Reflection (TIR) occurs.

This project applies concepts from Physics, Trigonometry, and Object-Oriented Programming (OOP) to solve engineering-related problems.

## 2. PROJECT OBJECTIVES

- Apply Snell's Law to calculate the angle of refraction.
- Calculate the critical angle between two optical media.
- Determine whether Total Internal Reflection occurs.
- Simulate light behavior at different incident angles.
- Demonstrate Object-Oriented Programming concepts in Java.

## 3. ENGINEERING FORMULAS

Snell's Law:

n₁ sin θ₁ = n₂ sin θ₂

Angle of Refraction:

θ₂ = sin⁻¹((n₁ sin θ₁) / n₂)

Critical Angle:

θc = sin⁻¹(n₂ / n₁)

Total Internal Reflection:

Total Internal Reflection occurs when light travels from a medium with a higher refractive index to a medium with a lower refractive index, and the incident angle is greater than the critical angle.

Conditions:
- n₁ > n₂
- θ₁ > θc

## 4. MAIN FEATURES

1. Refractive Index Input - Allows users to enter the refractive indices of two different optical media.
2. Refraction Angle Calculator - Calculates the angle of refraction using Snell's Law.
3. Critical Angle Calculator - Determines the critical angle when applicable.
4. Total Internal Reflection Checker - Checks whether Total Internal Reflection occurs.
5. Refraction Simulation - Tests multiple incident angles using arrays and loops.
6. Medium Information Display - Displays the refractive indices and their ratio.

## 5. OBJECT-ORIENTED PROGRAMMING IMPLEMENTATION

- Encapsulation: Uses private attributes to protect the refractive index values.
- Constructors: Implements default and parameterized constructors.
- Mutators (Setters): Validates input values before assigning them.
- Accessors (Getters): Retrieves the stored refractive indices.
- Behavioral Methods: Performs engineering calculations and simulations.
- Multi-Class Separation: Separates the model class from the main driver class.

## 6. PROJECT STRUCTURE

Main.java
Handles user interaction, menu selections, and formatted console output.

SnellsLawRayTracer.java
Contains the engineering formulas, calculations, validation, and simulation methods.

## 7. TECHNOLOGIES USED

- Java Programming Language
- Java Development Kit (JDK)
- Java Scanner Class
- Java Math Library
- Object-Oriented Programming

## 8. HOW TO RUN THE PROGRAM

1. Open a Java IDE such as NetBeans, IntelliJ IDEA, or VS Code.
2. Create a new Java project.
3. Add Main.java and SnellsLawRayTracer.java.
4. Make sure both files are in the same package.
5. Run Main.java.
6. Select an option from the displayed menu.
7. Enter the required refractive indices and incident angles.

## 9. EXPECTED OUTPUT

The program provides the following results:

- Refractive indices of both optical media.
- Calculated angle of refraction.
- Critical angle when applicable.
- Total Internal Reflection status.
- Formatted simulation table showing different incident angles and their corresponding results.

## 10. CONCLUSION

The Snell's Law Refraction & Critical Angle Ray Tracer demonstrates how mathematical and physical principles can be applied through Java programming.

By implementing Object-Oriented Programming concepts, the application provides an organized and interactive way to calculate and simulate light refraction and Total Internal Reflection.

This project enhances the understanding of engineering principles while developing practical Java programming and problem-solving skills.

---

Developed by: Christine Angel B. Robillos  
Course: Bachelor of Science in Computer Engineering (BSCpE - 1)
