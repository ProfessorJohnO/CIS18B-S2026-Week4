package edu.norcocollege.cis18b.weekx.mini02;

public class FinallyDemo {
    public static void main(String[] args) {
        // Print "Opening alert stream..."
        System.out.println("Opening alert stream...");

         // Stimulate failure
         // handle error with message from "ex"
         // Finally prints "Closing alert stream..."
        try {
            throw new RuntimeException("Connection has falied");
        } catch (RuntimeException ex) {
                System.out.println("Handling error: " + ex.getMessage() );
        } finally {
            System.out.println("Closing alert stream...");

        }
    }
}
