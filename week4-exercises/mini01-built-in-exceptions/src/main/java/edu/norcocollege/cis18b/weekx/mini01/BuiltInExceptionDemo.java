package edu.norcocollege.cis18b.weekx.mini01;

public class BuiltInExceptionDemo {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;
        String[] alerts = {"CPU High", "Disk Full", "Login Failure"};

        // TODO: Use try/catch to handle division by zero.
        // Expected friendly message example: Cannot divide by zero.
        try
        {
            int quotient;
            int remainder;

            quotient = numerator/denominator;

            System.out.println("The answer to " + numerator + "/" + denominator + " = " + quotient + "\n");

            if (remainder > 0)
            {
                System.out.println("With a remainder of " + remainder + "\n");
            }
        }

        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero.\n");
        }

        // TODO: Use try/catch to handle an invalid alert index.
        // Purposely try an out-of-range index so the catch block runs.
        // Expected friendly message example: Invalid alert index.
        try
        {
            System.out.println(alerts[5]);
        }

        catch(ArrayIndexOutOfBoundsException a)
        {
            System.out.println("Caught exception: " + a.getMessage());

            System.out.println("Invalid alert index.\n");
        }

        finally
        {
            System.out.println("Possible alerts: \n");
            System.out.println(alerts[0] + ": Close apps.\n");
            System.out.println(alerts[1] + ": Try deleting some files.\n");
            System.out.println(alerts[2] + ": Check that login credentials are correct.\n")
        }

        System.out.println("Program completed.");
    }
}
