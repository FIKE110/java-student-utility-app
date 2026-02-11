package com.fortune;

import java.util.Scanner;

public class StudentUtilityApp {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choice;
        
        do {
            displayMenu();
            choice = scanner.nextInt();
            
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
    
    private static void addTwoNumbers() {
        System.out.println("\n--- Add Two Numbers ---");
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        int sum = num1 + num2;
        System.out.println("Result: " + num1 + " + " + num2 + " = " + sum);
    }
    
    private static void checkEvenOrOdd() {
        System.out.println("\n--- Check EVEN or ODD ---");
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        String result = (number % 2 == 0) ? "EVEN" : "ODD";
        System.out.println(number + " is " + result);
    }
    
    private static void printNumbersToN() {
        System.out.println("\n--- Print Numbers from 1 to N ---");
    }
    
    private static void displayDayOfWeek() {
        System.out.println("\n--- Display Day of the Week ---");
    }
    
    private static void exitProgram() {
        System.out.println("\nThank you for using the app");
    }
}
