package edu.norcocollege.cis18b.weekx.mini03;

public class AlertValidatorDemo {

    public static void validateAlert(Alert alert) throws InvalidAlertException {

        // message check (null or blank)
        if (alert.getMessage() == null || alert.getMessage().trim().isEmpty()) {
            throw new InvalidAlertException("Message cannot be null or blank");
        }

        // level check
        if (alert.getLevel() == null) {
            throw new InvalidAlertException("Level cannot be null");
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