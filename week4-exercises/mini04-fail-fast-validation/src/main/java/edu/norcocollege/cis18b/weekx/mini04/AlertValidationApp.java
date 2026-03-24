package edu.norcocollege.cis18b.weekx.mini04;

import javax.xml.validation.Validator;

public class AlertValidationApp {
    public static void main(String[] args) {
        AlertValidator validator = new AlertValidator();

        Alert validAlert = new Alert(1, "CPU usage high", AlertLevel.WARNING);
        Alert invalidAlert = new Alert(2, "   ", null);

        // Run validator object with validAlert
        // Catch InvalidAlertException if alert is invalid
        try {
            validator.validate(validAlert);
            System.out.println("New alert was detected");
        } catch (InvalidAlertException e){
            System.out.println("Invalid Alert:" + e.getMessage());
        }

        // Run validator object with invalidAlert
        // Catch InvalidAlertException if alert is invalid
        // Finally prints "Closing alert stream..."
        try {
            validator.validate(invalidAlert);
            System.out.println("New alert was detected");
        } catch (InvalidAlertException ex)
        {
            System.out.println("Invalid Alert: " + ex.getMessage());
        } finally {
            System.out.println("closing alert stream...");
        }

    }
}
