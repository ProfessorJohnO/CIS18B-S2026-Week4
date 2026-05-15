package edu.norcocollege.cis18b.weekx.mini09;

public class DecoratorApp {
    public static void main(String[] args) {

        Alert alert = new Alert(1, "CPU usage exceeded threshold", AlertLevel.CRITICAL);

        // Create basic handler
        AlertHandler handler = new BasicAlertHandler();

        // Wrap it with logging decorator
        handler = new LoggingAlertHandlerDecorator(handler);

        // Handle alert
        handler.handle(alert);
    }
}