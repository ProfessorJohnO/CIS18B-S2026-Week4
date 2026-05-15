package edu.norcocollege.cis18b.weekx.mini10;

public class AlertService {
    private final AlertRepository repository;
    private final AlertValidator validator = new AlertValidator();

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public void processAlert(Alert alert) throws InvalidAlertException, AlertStorageException {

        // 1. Validate alert
        validator.validate(alert);

        // 2. Save alert
        repository.save(alert);
    }

    public int getAlertCount() {
        return repository.findAll().size();
    }
}