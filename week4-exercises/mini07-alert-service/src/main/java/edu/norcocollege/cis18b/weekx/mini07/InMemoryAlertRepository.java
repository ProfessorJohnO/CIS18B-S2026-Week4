package edu.norcocollege.cis18b.weekx.mini07;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAlertRepository implements AlertRepository {
    private final List<Alert> alerts = new ArrayList<>();

    @Override
    public void save(Alert alert) throws AlertStorageException {
        // TODO: Save the alert or simulate a failure.
        throw new AlertStorageException("Storage usage exceeds threshold");
    }

    public List<Alert> findAll() {
        return new ArrayList<>(alerts);
    }
}
