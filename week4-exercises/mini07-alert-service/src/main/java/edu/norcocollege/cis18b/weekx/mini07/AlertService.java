package edu.norcocollege.cis18b.weekx.mini07;

public class AlertService {
    private final AlertRepository repository;
    private final AlertValidator validator;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
        this.validator = new AlertValidator();
    }

    public void processAlert(Alert alert)
            throws InvalidAlertException, AlertStorageException, AlertProcessingException {
                try {
                // TODO: Validate the alert.
                AlertValidator.validate(alert);
                // TODO: Save the alert.
                repository.save(alert);
                System.out.println("Alert being processed...");
                // TODO: Wrap unexpected errors in AlertProcessingException.
                }
                catch (InvalidAlertException | AlertStorageException e) {
                    throw e;
                } catch (Exception e) {
                    throw new AlertProcessingException("Failed to process alert.", e);
                }
    }
}
