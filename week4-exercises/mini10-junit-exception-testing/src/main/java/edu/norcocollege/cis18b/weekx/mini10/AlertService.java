package edu.norcocollege.cis18b.weekx.mini10;

public class AlertService {
    private final AlertRepository repository;
    private final AlertValidator validator = new AlertValidator();

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public void processAlert(Alert alert) throws InvalidAlertException, AlertStorageException {
        // Runs alert through AlertValidator object then saves it to repository
        validator.validate(alert);
        repository.save(alert);
    }

    public int getAlertCount() {
        return repository.findAll().size();
    }
}
