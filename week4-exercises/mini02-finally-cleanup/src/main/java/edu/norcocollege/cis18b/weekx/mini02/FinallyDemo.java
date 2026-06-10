package edu.norcocollege.cis18b.weekx.mini02;

public class FinallyDemo {
    public static void main(String[] args) {
        // Opening message
        System.out.println("Opening alert stream...");
        
        try {
            // Runtime exception thrown
            throw new RuntimeException("Simulated alert stream failure.");
        } catch (RuntimeException ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            // Cleanup message
            System.out.println("Closing alert stream...");
        }
    }
}
