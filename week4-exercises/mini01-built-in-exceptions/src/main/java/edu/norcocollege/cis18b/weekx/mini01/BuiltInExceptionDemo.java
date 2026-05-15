package edu.norcocollege.cis18b.weekx.mini01;

public class BuiltInExceptionDemo {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        String[] alerts = {"CPU High", "Disk Full", "Login Failure"};

        // Division by zero handling
        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        // Array index error handling
        try {
            System.out.println(alerts[10]); // intentionally out of bounds
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid alert index.");
        }

        System.out.println("Program completed.");
    }
}