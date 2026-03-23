package edu.norcocollege.cis18b.weekx.mini04;

public class AlertValidationApp {
    public static void main(String[] args) {
        AlertValidator validator = new AlertValidator();

        Alert validAlert = new Alert(1, "CPU usage high", AlertLevel.WARNING);
        Alert invalidAlert = new Alert(2, "   ", null);

        try {
            validator.validate(validAlert);
            System.out.println("Valid alert passed validation.");
        } catch (InvalidAlertException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }

        try {
            validator.validate(invalidAlert);
            System.out.println("Invalid alert passed validation.");
        } catch (InvalidAlertException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }
    }
}