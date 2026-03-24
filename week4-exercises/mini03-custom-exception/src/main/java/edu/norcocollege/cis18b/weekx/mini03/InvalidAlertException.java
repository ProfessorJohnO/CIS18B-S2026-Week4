package edu.norcocollege.cis18b.weekx.mini03;

// custoom exception extends Exception
public class InvalidAlertException extends Exception {
    // constructor for custom exception
    public InvalidAlertException(String message) {
        super(message);
    }
}
