package edu.norcocollege.cis18b.weekx.mini06;

public class InMemoryAlertRepository implements AlertRepository {

    @Override
    public void save(Alert alert) throws AlertStorageException {
        try {
            // Simulate low-level failure
            throw new RuntimeException("Database connection failed");

        } catch (RuntimeException ex) {
            // Translate exception (wrap it)
            throw new AlertStorageException("Failed to save alert", ex);
        }
    }
}