package edu.norcocollege.cis18b.weekx.mini08;

public class ObserverApp {
    public static void main(String[] args) {
        AlertService service = new AlertService();
        Alert alert = new Alert(1, "Memory usage exceeded allocated amount", AlertLevel.CRITICAL);

        // Registers 2 observers
        service.addObserver(new EmailAlertObserver());
        service.addObserver(new LogAlertObserver());

        // Alert processes
        service.processAlert(alert);

    }
}
