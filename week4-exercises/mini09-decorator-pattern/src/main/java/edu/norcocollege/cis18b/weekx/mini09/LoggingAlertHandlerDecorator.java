package edu.norcocollege.cis18b.weekx.mini09;

public class LoggingAlertHandlerDecorator implements AlertHandler {
    private final AlertHandler wrappedHandler;

    public LoggingAlertHandlerDecorator(AlertHandler wrapped) {
        this.wrappedHandler = wrapped;
    }

    @Override
    public void handle(Alert alert) {
        // TODO: Print a message before delegating.
        System.out.println("LOG: Starting alert handling for: " + alert.getMessage());
        // TODO: Call the wrapped handler.
        wrappedHandler.handle(alert);
        // TODO: Print a message after delegating.
        System.out.println("LOG: Finished alert handling for: " + alert.getMessage());
    }
}
