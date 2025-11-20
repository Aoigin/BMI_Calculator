package service;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NormalCalculator {

    private static double memory = 0.0;
    private static String oper = "[+\\-*/^=]";

    /*
     *dấu \\ trong regex là "escape" 
     *nghĩa là khi nhập đc 1 dấu là nó sẽ thoát luôn để không bị ảnh hưởng bởi
    những dấu khác
     *ngăn chặn các trường hợp +-, **, /+...
     */
    public static void calculate(Scanner scanner) {
        System.out.println("--- Normal Calculator ---");
        while (true) {
            try {
                System.out.print("Enter number: ");
                memory = scanner.nextDouble();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input or operation");
                scanner.nextLine();
            }
        }

        String operator;
        while (true) {
            System.out.print("Enter Operator (+, -, *, /, ^, =): ");
            operator = scanner.nextLine().trim();
            if (!isValidOperator(operator)) {
                System.out.println("Invaliddddd");
                continue;
            }
            if (operator.equals("=")) {
                System.out.println("Result: " + memory);
                break;
            }

            double next;
            while (true) {
                try {
                    System.out.print("Enter number: ");
                    next = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input or operation");
                    scanner.nextLine();
                }
            }
            memory = performOperation(memory, next, operator);
            System.out.println("Memory: " + memory);

        }

    }

    private static double performOperation(double a, double b, String operator) {
        switch (operator) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    System.out.println("Division by zero");
                    return a;
                } else {
                    return a / b;
                }
            case "^":
                return Math.pow(a, b);
            default:
                return a;
        }
    }

    public static boolean isValidOperator(String operator) {
        return operator.matches(oper);

    }
}
