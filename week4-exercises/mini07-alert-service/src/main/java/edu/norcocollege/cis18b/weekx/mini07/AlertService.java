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

        // Run validator object with alert object
        // Save alert to repository
        // Throw InvalidAlertException if alert is invalid
        // Wrap unexcepted errors in AleretProcessingException
         try {
            validator.validate(alert);
            repository.save(alert);
        } catch (InvalidAlertException ex) {
            System.out.println("Invalid Alert: " + ex.getMessage());
        } catch (AlertStorageException ex) {
            throw new AlertProcessingException("Unexpected error occurred", ex);
        }
    }
}

