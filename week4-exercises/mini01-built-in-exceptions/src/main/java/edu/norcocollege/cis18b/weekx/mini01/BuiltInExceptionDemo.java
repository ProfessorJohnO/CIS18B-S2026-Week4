package edu.norcocollege.cis18b.weekx.mini01;

public class BuiltInExceptionDemo {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        String[] alerts = {"CPU High", "Disk Full", "Login Failure"};

        // Handle dividing numerator with denominator 
        // Print result
        // Catch ArithmeticException
        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e){
            System.out.println("Error: Cannot divide by zero.");
        }

        // Handle printing index 3 from array
        // Print result
        // Catch IndexOutOfBoundsException
        try {
            String index = alerts[3];
            System.out.println(index);
        } catch(IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid alert index.");
        }

        // Print "Program completed"
        System.out.println("Program completed.");
    }
}
