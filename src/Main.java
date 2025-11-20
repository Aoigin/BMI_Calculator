
import service.NormalCalculator;
import service.BMICalculator;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            displayMenu();
            try {
                System.out.print("Please choose one option: ");
             choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        NormalCalculator.calculate(scanner);
                        break;
                    case 2:
                        BMICalculator.calculateBMI(scanner);
                        break;
                    case 3:
                        System.out.println("Exiting the program.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input of choice. Try again");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("========= Calculator Program =========");
        System.out.println("1. Normal Calculator");
        System.out.println("2. BMI Calculator");
        System.out.println("3. Exit");
    }
}
