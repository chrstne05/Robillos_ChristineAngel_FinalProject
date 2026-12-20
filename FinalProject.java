/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finalproject;
import java.util.Scanner;
/**
 *
 * @author chris
 */
public class FinalProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        SnellsLawRayTracer tracer = new SnellsLawRayTracer();

        int choice;

        do {
            
            System.out.println("===========================================");
            System.out.println("     SNELL'S LAW REFRACTION RAY TRACER");
            System.out.println("===========================================");
            System.out.println("1. Enter Refractive Indices");
            System.out.println("2. Calculate Refraction Angle");
            System.out.println("3. Calculate Critical Angle");
            System.out.println("4. Check Total Internal Reflection");
            System.out.println("5. Run Refraction Simulation");
            System.out.println("6. Display Medium Information");
            System.out.println("7. Exit");
            System.out.println("===========================================");

            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                input.next();
                System.out.print("Enter your choice: ");
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    
                    System.out.println();
                    System.out.print("Enter refractive index n1: ");
                    double n1 = input.nextDouble();

                    System.out.print("Enter refractive index n2: ");
                    double n2 = input.nextDouble();

                    tracer = new SnellsLawRayTracer(n1, n2);

                    System.out.println("Refractive indices updated!");

                    System.out.println();
                    
                    break;

                case 2:

                    System.out.println();
                    System.out.print("Enter incident angle (0-90): ");
                    double angle = input.nextDouble();

                    double refracted = tracer.calculateRefractionAngle(angle);

                    if (refracted == -1) {
                        System.out.println("No refraction angle: Total Internal Reflection or invalid angle.");
                    } else {
                        System.out.printf("Angle of Refraction: %.2f degrees%n", refracted);
                    }
                    System.out.println();

                    break;

                case 3:
                    
                    System.out.println();
                    double critical = tracer.calculateCriticalAngle();

                    if (critical == -1) {
                        System.out.println("No critical angle. Medium 1 must be optically denser than Medium 2.");
                    } else {
                        System.out.printf("Critical Angle: %.2f degrees%n", critical);
                    }                   
                    System.out.println();
                    
                    break;

                case 4:

                    System.out.println();
                    System.out.print("Enter incident angle: ");
                    double incident = input.nextDouble();

                    if (incident < 0 || incident > 90) {
                        System.out.println("Invalid angle!");
                    } else if (tracer.isTotalInternalReflection(incident)) {
                        System.out.println("RESULT: TOTAL INTERNAL REFLECTION OCCURS!");
                    } else {
                        System.out.println("RESULT: REFRACTION OCCURS.");
                    }
                    System.out.println();
                    
                    break;

                case 5:
                    
                    System.out.println();
                    double[] angles = {
                        0, 10, 20, 30, 40,
                        50, 60, 70, 80, 90
                    };
                    tracer.performSimulation(angles);
                    System.out.println();
                    
                    break;

                case 6:

                    System.out.println();
                    tracer.displayMediumInformation();
                    System.out.println();
                    
                    break;

                case 7:
                    System.out.println();
                    System.out.println("Thank you for using Snell's Law Ray Tracer!");
                    System.out.println();
                    
                    break;

                default:
                    
                    System.out.println();
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        } while (choice != 7);
    }
    
}
