package edu.norcocollege.cis18b.weekx.mini10;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        // Throws exception if alert is null
        if (alert == null) {
            throw new InvalidAlertException("Alert cannot be null");
        }
        // Throws exception if alert id is negative
        if (alert.id() <= 0) {
            throw new InvalidAlertException("Alert id must be positive");
        }
        // Throws exception if alert message is null or blank
        if (alert.message() == null || alert.message().isBlank()) {
            throw new InvalidAlertException("Alert message cannot be null or blank");
        }
        // Throws exception if alert level is null
        if (alert.level() == null) {
            throw new InvalidAlertException("Alert level cannot be null");
        }
    }
}
