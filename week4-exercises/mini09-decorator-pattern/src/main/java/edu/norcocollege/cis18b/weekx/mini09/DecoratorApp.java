package edu.norcocollege.cis18b.weekx.mini09;

public class DecoratorApp {
    public static void main(String[] args) {
        Alert alert = new Alert(1, "CPU usage exceeded threshold", AlertLevel.CRITICAL);

        // TODO: Create a BasicAlertHandler.
        AlertHandler basicHandler = new BasicAlertHandler();
        // TODO: Wrap it in LoggingAlertHandlerDecorator.
        AlertHandler loggingHandler = new LoggingAlertHandlerDecorator(basicHandler);
        // TODO: Handle the alert.
        loggingHandler.handle(alert);
    }
}
