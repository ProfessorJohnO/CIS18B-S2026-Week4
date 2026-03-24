package edu.norcocollege.cis18b.weekx.mini03;

public class Alert {
    /** TODO: Add id, message, and level to the Alert class */
    private int id = 0;
    private String message = " ";
    private AlertLevel level;
    
    public Alert(int id, String message, AlertLevel level) {
        this.id = id;
        this.message = message;
        this.level = level;
    }

    /* TODO: Create getters and setters for this as well */
    // Message getter
    public String getMessage() {
        return message;
    }
    // Message setter
    public void setMessage(String message) {
        this.message = message;
    }

    // ID getter
    public int getId() {
        return id;
    }
    // ID setter
    public void setId(int id) {
        this.id = id;
    }

    // Alert Level getter
    public AlertLevel getLevel() {
        return level;
    }
    // Alert Level setter
    public void setLevel(AlertLevel level) {
        this.level = level;
    }

}
