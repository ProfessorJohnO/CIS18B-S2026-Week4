package edu.norcocollege.cis18b.weekx.mini04;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        // TODO: Throw if alert is null.
        // TODO: Throw if alert message is null or blank.
        // TODO: Throw if alert level is null.
        if (alert == null) {
            throw new InvalidAlertException("Alert cannot be nulll");
        }
        if (alert.getId() <= 0) {
            throw new InvalidAlertException("Alert id must be positive");
        }
        if (alert.getMessage() == null || alert.getMessage() == "") {
            throw new InvalidAlertException("Alert message is null or blank");
        }
        if (alert.getLevel() == null) {
            throw new InvalidAlertException("Alert level is null");
        }
    }
}
