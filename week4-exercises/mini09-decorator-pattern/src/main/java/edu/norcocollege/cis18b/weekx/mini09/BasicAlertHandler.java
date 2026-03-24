package edu.norcocollege.cis18b.weekx.mini09;

public class BasicAlertHandler implements AlertHandler {
    @Override
    public void handle(Alert alert) {
        // TODO: Print a message that the alert is being handled.
        System.out.println("Current Alert being handled: " + alert.message());
    }
}
