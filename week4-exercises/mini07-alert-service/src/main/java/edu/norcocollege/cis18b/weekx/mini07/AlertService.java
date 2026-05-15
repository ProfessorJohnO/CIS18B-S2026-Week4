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
            // 1. Validate alert
            validator.validate(alert);

            // 2. Save alert
            repository.save(alert);

        } catch (InvalidAlertException | AlertStorageException e) {
            // known exceptions → rethrow directly
            throw e;

        } catch (Exception e) {
            // unexpected exceptions → wrap them
            throw new AlertProcessingException(
                    "Unexpected error while processing alert", e
            );
        }
    }
}