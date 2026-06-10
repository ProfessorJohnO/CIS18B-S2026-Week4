package edu.norcocollege.cis18b.weekx.mini01;

public class BuiltInExceptionDemo {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        String[] alerts = {"CPU High", "Disk Full", "Login Failure"};

        // Division by zero
        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        // Invalid array index
        try {
            String alert = alerts[10];
            System.out.println("Alert: " + alert);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid alert index.");
        }

        System.out.println("Program completed.");
    }
}
