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
        // TODO: Validate the alert.
        try {
            validator.validate(alert);
            repository.save(alert); 
        } catch (InvalidAlertException ex) {
            throw ex;
        } catch (AlertStorageException ex) {
            throw ex;
        }
        // TODO: Save the alert.
        // TODO: Wrap unexpected errors in AlertProcessingException.
        catch (Exception ex) {
            throw new AlertProcessingException("Unexpected error while processing alert", ex);
        }
    }
}
