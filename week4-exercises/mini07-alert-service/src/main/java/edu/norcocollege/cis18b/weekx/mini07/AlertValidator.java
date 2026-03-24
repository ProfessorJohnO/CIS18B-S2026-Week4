package edu.norcocollege.cis18b.weekx.mini07;

public class AlertValidator {
    public static void validate(Alert alert) throws InvalidAlertException {
        // TODO: Validate alert fields.
        if (alert == null) {
            System.out.println("Alert can not be null");
        }
        if (alert.getMessage() == null || alert.getMessage().isBlank()) {
            System.out.println("Message can not be null or blank");
        }
        if (alert.getLevel() == null) {
            System.out.println("Alert level can not be null");
        }
    }
}
