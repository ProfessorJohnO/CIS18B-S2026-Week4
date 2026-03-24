package edu.norcocollege.cis18b.weekx.mini08;

public class ObserverApp {
    public static void main(String[] args) {
        AlertService service = new AlertService();
        // TODO: Register at least two observers.
        service.addObserver(new EmailAlertObserver());
        service.addObserver(new LogAlertObserver());
        // TODO: Process one alert.
        Alert alert = new Alert(1, "Unauthorized login attemp", AlertLevel.CRITICAL);
        service.processAlert(alert);
    }
}
