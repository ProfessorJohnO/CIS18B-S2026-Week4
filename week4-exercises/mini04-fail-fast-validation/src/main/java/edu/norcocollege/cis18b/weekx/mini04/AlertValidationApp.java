package edu.norcocollege.cis18b.weekx.mini04;

public class AlertValidationApp {
    public static void main(String[] args) {
        AlertValidator validator = new AlertValidator();

        Alert validAlert = new Alert(1, "CPU usage high", AlertLevel.WARNING);
        Alert invalidAlert = new Alert(2, "   ", null);

        // TODO: Validate the valid alert and print a success message.
        try
        {
            validator.validate(validAlert);

            System.out.println("This is a valid alert.\n");

            validator.validate(invalidAlert);
        }

        // TODO: Validate the invalid alert and print the exception message.
        catch (invalidAlertException IA)
        {
            System.out.println("Invalid Alert: " + IA.getMessage() + "\n");
        }
    }
}
