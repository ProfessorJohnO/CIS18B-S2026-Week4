package edu.norcocollege.cis18b.weekx.mini02;

public class FinallyDemo {
    public static void main(String[] args) {

        // Print opening message
        System.out.println("Opening alert stream...");

        try {
            // Force an error
            throw new RuntimeException("Connection failed");
        } catch (RuntimeException ex) {
            // Friendly error message
            System.out.println("Error: " + ex.getMessage());
        } finally {
            // Always runs
            System.out.println("Closing alert stream...");
        }
    }
}