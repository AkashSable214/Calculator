package com.app;

import java.util.Scanner;

public class Calculator {

    public double addition(double a, double b) {
        return a + b;
    }

    public double subtraction(double a, double b) {
        return a - b;
    }

    public double multiplication(double a, double b) {
        return a * b;
    }

    public double division(double a, double b) {
        if (b == 0) {
            System.out.println("Division by zero is not allowed.");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calculator = new Calculator();
        int choice;

        do {
            System.out.println("\n1 - Addition (+)");
            System.out.println("2 - Subtraction (-)");
            System.out.println("3 - Multiplication (*)");
            System.out.println("4 - Division (/)");
            System.out.println("5 - Exit");
            
            System.out.print("Select an operation: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double a = sc.nextDouble();
                System.out.print("Enter second number: ");
                double b = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Addition: " + calculator.addition(a, b));
                        break;
                    case 2:
                        System.out.println("Subtraction: " + calculator.subtraction(a, b));
                        break;
                    case 3:
                        System.out.println("Multiplication: " + calculator.multiplication(a, b));
                        break;
                    case 4:
                        System.out.println("Division: " + calculator.division(a, b));
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
