package edu.norcocollege.cis18b.weekx.mini08;

import java.util.ArrayList;
import java.util.List;

public class AlertService {
    private final List<AlertObserver> observers = new ArrayList<>();

    public void addObserver(AlertObserver observer) {
        // Add observer
        observers.add(observer);
    }

    public void processAlert(Alert alert) {
        System.out.println("Processing alert: " + alert.message());
        // Notify all alerts
        for (AlertObserver o : observers) {
            o.onAlert(alert);
        }
    }
}
