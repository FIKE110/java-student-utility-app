package com.fortune;

import java.util.Scanner;

public class StudentUtilityApp {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choice = 0;
        boolean validInput;
        
        do {
            displayMenu();
            validInput = false;
            while (!validInput) {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    validInput = true;
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next();
                    System.out.print("Enter your choice (1-5): ");
                }
            }
            
            switch (choice) {
                case 1:
                    addTwoNumbers();
                    break;
                case 2:
                    checkEvenOrOdd();
                    break;
                case 3:
                    printNumbersToN();
                    break;
                case 4:
                    displayDayOfWeek();
                    break;
                case 5:
                    exitProgram();
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        } while (choice != 5);
    }
    
    private static void displayMenu() {
        System.out.println("\n===== STUDENT UTILITY APP =====");
        System.out.println("1. Add Two Numbers");
        System.out.println("2. Check EVEN or ODD");
        System.out.println("3. Print Numbers from 1 to N");
        System.out.println("4. Display Day of the Week");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }
    
    private static int getValidInt(String prompt) {
        int value = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }
        return value;
    }
    
    private static void addTwoNumbers() {
        System.out.println("\n--- Add Two Numbers ---");
        int num1 = getValidInt("Enter first number: ");
        int num2 = getValidInt("Enter second number: ");
        int sum = num1 + num2;
        System.out.println("Result: " + num1 + " + " + num2 + " = " + sum);
    }
    
    private static void checkEvenOrOdd() {
        System.out.println("\n--- Check EVEN or ODD ---");
        int number = getValidInt("Enter a number: ");
        String result = (number % 2 == 0) ? "EVEN" : "ODD";
        System.out.println(number + " is " + result);
    }
    
    private static void printNumbersToN() {
        System.out.println("\n--- Print Numbers from 1 to N ---");
        int n = getValidInt("Enter a number N: ");
        if (n < 1) {
            System.out.println("Please enter a positive number greater than 0.");
            return;
        }
        System.out.print("Numbers: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i);
            if (i < n) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
    
    private static void displayDayOfWeek() {
        System.out.println("\n--- Display Day of the Week ---");
        int day = getValidInt("Enter a number (1-7): ");
        String dayName;
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println(day + " -> " + dayName);
    }
    
    private static void exitProgram() {
        System.out.println("\nThank you for using the app");
    }
}
