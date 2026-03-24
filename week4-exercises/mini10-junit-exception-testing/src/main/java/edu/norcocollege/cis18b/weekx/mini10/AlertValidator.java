package edu.norcocollege.cis18b.weekx.mini10;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        // TODO: Throw if alert is null.
        if(alert == null) {
            throw new InvalidAlertException("Alert cannot be null");
        }

        if(alert.getMessage() == null || alert.getMessage().trim().isEmpty()){
            throw new InvalidAlertException("Message cannot be blank");
        }
        // TODO: Throw if message is null or blank.
        if(alert.getLevel() == null) {
            throw new InvalidAlertException("Level cannot be null");
        }
    }
}
