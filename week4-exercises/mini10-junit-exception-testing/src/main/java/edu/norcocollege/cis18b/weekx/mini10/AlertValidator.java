package edu.norcocollege.cis18b.weekx.mini10;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        // Check if the alert object itself is null
        if (alert == null) {
            throw new InvalidAlertException("Alert cannot be null.");
        }

        // Check if the message is null or blank
        if (alert.message() == null || alert.message().isBlank()) {
            throw new InvalidAlertException("Alert message cannot be null or blank.");
        }

        // Check if the alert level is null
        if (alert.level() == null) {
            throw new InvalidAlertException("Alert level cannot be null.");
        }
    }
}
