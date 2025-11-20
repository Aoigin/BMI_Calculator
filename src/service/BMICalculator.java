package service;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BMICalculator {

    public static void calculateBMI(Scanner scanner) {
        double bmi = 0.0;
        double weight = 0.0;
        double height = 0.0;

        System.out.println("--- BMI Calculator ---");

        while (true) {
            try {
                System.out.print("Enter weight (kg): ");
                weight = scanner.nextDouble();
                if (weight <= 0.0) {
                    System.out.println("Weight must be greater than 0.");
                    continue;
                }
                break; 
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clear buffer
            }
        }

        while (true) {
            try {
                System.out.print("Enter height (cm): ");
                height = scanner.nextDouble();
                if (height <= 0.0) {
                    System.out.println("Height must be greater than 0.");
                    continue;
                }
                break; 
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clear buffer
            }
        }

        bmi = weight / (height * height / 10000);
        String status = getBMIStatus(bmi);

        System.out.println("BMI Number: " + String.format("%.2f", bmi));
        System.out.println("BMI Status: " + status);
    }

    private static String getBMIStatus(double bmi) {
        if (bmi < 19) {
            return "Under-standard: BMI is less than 19";
        } else if (bmi <= 25) {
            return "Standard: BMI is between 19-25";
        } else if (bmi <= 30) {
            return "Overweight: BMI is between 25-30";
        } else if (bmi <= 40) {
            return "Fat - should lose weight: BMI is between 30-40";
        } else {
            return "Very fat - should lose weight immediately: BMI is over 40";
        }
    }
}
