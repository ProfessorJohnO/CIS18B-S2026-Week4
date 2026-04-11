package edu.norcocollege.cis18b.weekx.mini10;

public class AlertValidator {
    public void validate(Alert alert) throws InvalidAlertException {
        // TODO: Throw if alert is null.
        if (alert == null)
        {
            throw new InvalidAlertException("Alert cannot be null.\n");
        }

        // TODO: Throw if message is null or blank.
        if (alert.message() == null || alert.message().isBlank())
        {
            throw new InvalidAlertException("Message cannot be null or blank.\n");
        }

        // TODO: Throw if level is null.
        if (alert.level() == null)
        {
            throw new InvalidAlertException("Level cannot be null.\n");
        }
    }
}
