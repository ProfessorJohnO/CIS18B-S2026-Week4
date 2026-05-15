package edu.norcocollege.cis18b.weekx.mini09;

public class LoggingAlertHandlerDecorator implements AlertHandler {
    private final AlertHandler wrapped;

    public LoggingAlertHandlerDecorator(AlertHandler wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void handle(Alert alert) {

        // Before delegation
        System.out.println("LOG: Starting alert handling -> " + alert.getMessage());

        // Call wrapped handler
        wrapped.handle(alert);

        // After delegation
        System.out.println("LOG: Finished alert handling -> " + alert.getMessage());
    }
}