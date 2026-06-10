package edu.norcocollege.cis18b.weekx.mini06;

public class InMemoryAlertRepository implements AlertRepository {
    @Override
    public void save(Alert alert) throws AlertStorageException {
        try {
            // Low-level simulated failure
            throw new RuntimeException("Simulated storage engine failure.");
        } catch (RuntimeException ex) {
            // TODO: Translate the exception into AlertStorageException.
            // Preserve the original cause.
            throw new AlertStorageException("Failed to save aleart...", ex);
        }
    }
}
