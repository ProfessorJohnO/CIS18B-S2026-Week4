package edu.norcocollege.cis18b.weekx.mini10;

public class AlertValidator {

    public void validate(Alert alert) throws InvalidAlertException {

        // 1. null alert check
        if (alert == null) {
            throw new InvalidAlertException("Alert cannot be null");
        }

        // 2. message check (null or blank)
        if (alert.getMessage() == null || alert.getMessage().trim().isEmpty()) {
            throw new InvalidAlertException("Alert message cannot be null or blank");
        }

        // 3. level check
        if (alert.getLevel() == null) {
            throw new InvalidAlertException("Alert level cannot be null");
        }
    }
}