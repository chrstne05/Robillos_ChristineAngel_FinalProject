/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author chris
 */
public class SnellsLawRayTracer {
    // Encapsulated private attributes
    private double n1;
    private double n2;

    // Default constructor
    public SnellsLawRayTracer() {
        this.n1 = 1.00;
        this.n2 = 1.50;
    }

    // Parameterized constructor
    public SnellsLawRayTracer(double n1, double n2) {
        setN1(n1);
        setN2(n2);
    }

    // Validated setters (Mutators)
    public void setN1(double n1) {
        if (n1 <= 0 || !Double.isFinite(n1)) {
            System.out.println("Error: Invalid refractive index n1. Defaulting to 1.00.");
            this.n1 = 1.00;
        } else {
            this.n1 = n1;
        }
    }

    public void setN2(double n2) {
        if (n2 <= 0 || !Double.isFinite(n2)) {
            System.out.println("Error: Invalid refractive index n2. Defaulting to 1.50.");
            this.n2 = 1.50;
        } else {
            this.n2 = n2;
        }
    }

    // Accessors (Getters)
    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    // Calculate critical angle
    public double calculateCriticalAngle() {
        if (n1 <= n2) {
            return -1;
        }

        return Math.toDegrees(Math.asin(n2 / n1));
    }

    // Check total internal reflection
    public boolean isTotalInternalReflection(double incidentAngle) {
        if (n1 <= n2) {
            return false;
        }

        double criticalAngle = calculateCriticalAngle();

        return incidentAngle > criticalAngle;
    }

    // Calculate angle of refraction using Snell's Law
    public double calculateRefractionAngle(double incidentAngle) {

        if (incidentAngle < 0 || incidentAngle > 90) {
            return -1;
        }

        if (isTotalInternalReflection(incidentAngle)) {
            return -1;
        }

        double sinTheta2
                = (n1 * Math.sin(Math.toRadians(incidentAngle))) / n2;

        // Prevent floating-point errors
        sinTheta2 = Math.max(-1, Math.min(1, sinTheta2));

        return Math.toDegrees(Math.asin(sinTheta2));
    }

    // Calculate refractive index ratio
    public double calculateIndexRatio() {
        return n1 / n2;
    }

    // Calculate deviation angle
    public double calculateDeviation(double incidentAngle) {

        double refractedAngle = calculateRefractionAngle(incidentAngle);

        if (refractedAngle == -1) {
            return -1;
        }

        return Math.abs(refractedAngle - incidentAngle);
    }

    // Display medium information
    public void displayMediumInformation() {
        System.out.println("========== MEDIUM INFORMATION ==========");
        System.out.printf("Medium 1 Refractive Index: %.2f%n", n1);
        System.out.printf("Medium 2 Refractive Index: %.2f%n", n2);
        System.out.printf("Index Ratio: %.4f%n", calculateIndexRatio());

        double criticalAngle = calculateCriticalAngle();

        if (criticalAngle == -1) {
            System.out.println("Critical Angle: Not applicable");
        } else {
            System.out.printf("Critical Angle: %.2f degrees%n", criticalAngle);
        }
    }

    // Perform parametric sweep
    public void performSimulation(double[] angles) {

        System.out.println("========== REFRACTION SIMULATION ==========");
        System.out.printf("%-15s %-18s %-20s %-15s%n", "Incident Angle", "Refracted Angle", "Deviation", "Result");
        System.out.println("---------------------------------------------------------------------");
        for (double angle : angles) {

            double refracted = calculateRefractionAngle(angle);
            double deviation = calculateDeviation(angle);

            if (refracted == -1) {

                System.out.printf("%-15.2f %-18s %-20s %-15s%n", angle, "N/A", "N/A", "TIR");

            } else {

                System.out.printf("%-15.2f %-18.2f %-20.2f %-15s%n", angle, refracted, deviation, "REFRACTION");
            }
        }
        System.out.println(
                "---------------------------------------------------------------------");
    }
}
