package edu.norcocollege.cis18b.weekx.mini06;

public interface AlertRepository {
    public void save(Alert alert) throws AlertStorageException;
}
