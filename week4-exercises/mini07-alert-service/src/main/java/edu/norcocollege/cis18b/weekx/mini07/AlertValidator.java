package edu.norcocollege.cis18b.weekx.mini07;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        
        // Check if alert object is null
        if (alert == null) {
            throw new InvalidAlertException("Alert cannot be null.");
        }

        // Validate message
        if (alert.message() == null || alert.message().isBlank()) {
            throw new InvalidAlertException("Alert message cannot be null or blank.");
        }

        // Validate level
        if (alert.level() == null) {
            throw new InvalidAlertException("Alert level cannot be null) ");
        }
    }
}
