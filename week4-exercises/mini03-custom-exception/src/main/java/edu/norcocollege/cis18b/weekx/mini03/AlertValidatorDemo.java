package edu.norcocollege.cis18b.weekx.mini03;

public class AlertValidatorDemo {

    public static void validateAlert(Alert alert) throws InvalidAlertException {
        // Check if message is null or blank
        if (alert.getMessage() == null || alert.getMessage().trim().isEmpty()) {
            throw new InvalidAlertException("Message cannot be null or blank.");
        }

        // Check if level is null
        if (alert.getLevel() == null) {
            throw new InvalidAlertException("Alert level cannot be null.");
        }
    }

    public static void main(String[] args) {
        Alert alert = new Alert(1, "", null);

        try {
            validateAlert(alert);
            System.out.println("Alert is valid.");
        } catch (InvalidAlertException ex) {
            System.out.println("Invalid alert: " + ex.getMessage());
        }
    }
}