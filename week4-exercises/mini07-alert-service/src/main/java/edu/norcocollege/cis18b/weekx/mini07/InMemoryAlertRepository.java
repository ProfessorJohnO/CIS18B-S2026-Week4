package edu.norcocollege.cis18b.weekx.mini07;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAlertRepository implements AlertRepository {
    private final List<Alert> alerts = new ArrayList<>();

    @Override
    public void save(Alert alert) throws AlertStorageException {
        // TODO: Save the alert or simulate a failure.
        try {
            throw new RuntimeException("Failure occurred in database");
        }
        catch (RuntimeException e) {
            throw new AlertStorageException("Failed to store alert", e);
        }
    }

    public List<Alert> findAll() {
        return new ArrayList<>(alerts);
    }
}
