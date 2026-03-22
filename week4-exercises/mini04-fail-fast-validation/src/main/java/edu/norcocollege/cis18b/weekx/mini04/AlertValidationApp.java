package edu.norcocollege.cis18b.weekx.mini04;

import javax.xml.validation.Validator;

public class AlertValidationApp {
    public static void main(String[] args) {
        AlertValidator validator = new AlertValidator();

        Alert validAlert = new Alert(1, "CPU usage high", AlertLevel.WARNING);
        Alert invalidAlert = new Alert(2, "   ", null);

        // TODO: Validate the valid alert and print a success message.
        // TODO: Validate the invalid alert and print the exception message.
        try {
            validator.validate(validAlert);
            System.out.println("The alert validation was successful");
        } catch (InvalidAlertException e){
            System.out.println("Invalid Alert:" + e.getMessage());
        }

        try {
            validator.validate(invalidAlert);
            System.out.println("The alert validation was successful");
        }
        catch (InvalidAlertException ex)
        {
            System.out.println("Invalid Alert: " + ex.getMessage());
        }
        finally {
            System.out.println("Program ended");
        }

    }
}
