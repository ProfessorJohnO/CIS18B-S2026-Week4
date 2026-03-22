package edu.norcocollege.cis18b.weekx.mini03;

public class AlertValidatorDemo {

    public static void validateAlert(Alert alert) throws InvalidAlertException {
        // TODO: Throw InvalidAlertException if the message is null or blank.
        // TODO: Throw InvalidAlertException if the level is null.
        if (alert.getMessage() == null || alert.getMessage() == "")
        {
            throw new InvalidAlertException("Alert message is blank or null");
        }
        if (alert.getLevel() == null)
        {
            throw new InvalidAlertException("Alert level is null");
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
