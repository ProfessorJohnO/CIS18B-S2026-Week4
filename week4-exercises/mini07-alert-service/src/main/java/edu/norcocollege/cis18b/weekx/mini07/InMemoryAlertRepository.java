package edu.norcocollege.cis18b.weekx.mini07;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAlertRepository implements AlertRepository {
    private final List<Alert> alerts = new ArrayList<>();

    @Override
    public void save(Alert alert) throws AlertStorageException {
        try {
            // Simulate low-level failure
            throw new RuntimeException("Simulated storage engine failure.");
        } catch (RuntimeException ex) {
            // Translate exception
            throw new AlertStorageException("Failed to save alert.");
        }
    }

    public List<Alert> findAll() {
        return new ArrayList<>(alerts);
    }
}
