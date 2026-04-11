package edu.norcocollege.cis18b.weekx.mini03;

public class AlertValidatorDemo {

    public static void validateAlert(Alert alert) throws InvalidAlertException {
        // TODO: Throw InvalidAlertException if the message is null or blank.
        if (alert.message == null || alert.message.isBlank())
        {
            throw new InvalidAlertException("Message cannot be null or blank.\n");
        }

        // TODO: Throw InvalidAlertException if the level is null.
        if (alert.level == null)
        {
            throw new InvalidAlertException("Level cannot be null.\n");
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
