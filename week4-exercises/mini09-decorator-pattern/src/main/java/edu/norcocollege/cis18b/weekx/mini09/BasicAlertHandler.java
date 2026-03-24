package edu.norcocollege.cis18b.weekx.mini09;

public class BasicAlertHandler implements AlertHandler {
    @Override
    public void handle(Alert alert) {
        
       // Message signfying alert is being handled
        System.out.println("The alert is being handled");
    }
}
