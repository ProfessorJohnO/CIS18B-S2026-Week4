package edu.norcocollege.cis18b.weekx.mini09;

public class DecoratorApp {
    public static void main(String[] args) {
        Alert alert = new Alert(1, "CPU usage exceeded threshold", AlertLevel.CRITICAL);

        // Creates BasicAlertHandler object
        BasicAlertHandler handle = new BasicAlertHandler();

        // Wraps BasicAlertHandler object in LoggingAlertHandlerDecorator object
        LoggingAlertHandlerDecorator decorate = new LoggingAlertHandlerDecorator(handle);
        
        // Handles alert
        decorate.handle(alert);
        
    }
}
