package edu.norcocollege.cis18b.weekx.mini09;

public class LoggingAlertHandlerDecorator implements AlertHandler {
    private final AlertHandler wrapped;

    public LoggingAlertHandlerDecorator(AlertHandler wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void handle(Alert alert) {
        
        // Prints message before delegating
        System.out.println("LOG: Alert received");

        // calls wrapped handler
        wrapped.handle(alert);

        // Prints message after delegating
        System.out.println("LOG: Alert processed");
    }
}
