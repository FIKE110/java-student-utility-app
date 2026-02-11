# Java Student Utility App

A console-based Java application that performs multiple operations using a menu-driven system.

## Features

1. **Add Two Numbers** - Performs arithmetic addition of two integers
2. **Check EVEN or ODD** - Determines if a number is even or odd using ternary operator
3. **Print Numbers from 1 to N** - Displays all numbers from 1 to a given number N
4. **Display Day of the Week** - Converts a number (1-7) to the corresponding day name
5. **Exit** - Terminates the application gracefully

## Technologies Used

- Java 17
- Maven
- Scanner for user input handling

## How to Run

### Prerequisites
- Java JDK 17 or higher installed
- Maven installed

### Steps

1. Clone or download the repository
2. Navigate to the project directory
3. Compile the application:
   ```bash
   mvn compile
   ```
4. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.fortune.StudentUtilityApp"
   ```
   Or run directly:
   ```bash
   java -cp target/classes com.fortune.StudentUtilityApp
   ```

## Sample Output

```
===== STUDENT UTILITY APP =====
1. Add Two Numbers
2. Check EVEN or ODD
3. Print Numbers from 1 to N
4. Display Day of the Week
5. Exit
Enter your choice (1-5): 1

--- Add Two Numbers ---
Enter first number: 10
Enter second number: 25
Result: 10 + 25 = 35

===== STUDENT UTILITY APP =====
1. Add Two Numbers
2. Check EVEN or ODD
3. Print Numbers from 1 to N
4. Display Day of the Week
5. Exit
Enter your choice (1-5): 2

--- Check EVEN or ODD ---
Enter a number: 7
7 is ODD

===== STUDENT UTILITY APP =====
1. Add Two Numbers
2. Check EVEN or ODD
3. Print Numbers from 1 to N
4. Display Day of the Week
5. Exit
Enter your choice (1-5): 3

--- Print Numbers from 1 to N ---
Enter a number N: 5
Numbers: 1 2 3 4 5

===== STUDENT UTILITY APP =====
1. Add Two Numbers
2. Check EVEN or ODD
3. Print Numbers from 1 to N
4. Display Day of the Week
5. Exit
Enter your choice (1-5): 4

--- Display Day of the Week ---
Enter a number (1-7): 3
3 -> Wednesday

===== STUDENT UTILITY APP =====
1. Add Two Numbers
2. Check EVEN or ODD
3. Print Numbers from 1 to N
4. Display Day of the Week
5. Exit
Enter your choice (1-5): 5

Thank you for using the app
```

## Author

CHIHURUM IKECHUKWU Fortune
