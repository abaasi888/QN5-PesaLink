import java.util.*;

public class PartA_LifeCycle {
    
    /**
     * CONSTRUCTOR - "The Birth Certificate"
     * Creates and initializes objects
     */
    static class NotificationMessage {
        private final String content;
        private final long timestamp;
        
        // Constructor - The moment of birth
        public NotificationMessage(String content) {
            this.content = content;
            this.timestamp = System.currentTimeMillis();
            System.out.printf("NEW MESSAGE BORN: '%s' at %d%n", content, timestamp);
        }
        
        public String getContent() { return content; }
        public long getTimestamp() { return timestamp; }
        
        // Called by JVM when object is destroyed
        @Override
        protected void finalize() throws Throwable {
            System.out.printf("MESSAGE DIED: '%s' (cleaned up by GC)%n", content);
            super.finalize();
        }
    }
    
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART A: THE JOURNEY OF AN OBJECT");
        System.out.println("Birth to Death");
        System.out.println("========================================\n");
        
        // Birth of objects
        System.out.println("CREATING OBJECTS (The Birth):");
        NotificationMessage msg1 = new NotificationMessage("Hello PesaLink!");
        NotificationMessage msg2 = new NotificationMessage("Transaction completed");
        NotificationMessage msg3 = new NotificationMessage("Low balance alert");
        
        // Objects are alive and used
        System.out.println("\nOBJECTS IN USE:");
        System.out.println("  - " + msg1.getContent());
        System.out.println("  - " + msg2.getContent());
        System.out.println("  - " + msg3.getContent());
        
        // Death of references - objects become eligible for GC
        System.out.println("\nREMOVING REFERENCES (The Death):");
        System.out.println("  - msg1 set to null: Ready for GC");
        msg1 = null;
        System.out.println("  - msg2 set to null: Ready for GC");
        msg2 = null;
        System.out.println("  - msg3 set to null: Ready for GC");
        msg3 = null;
        
        // Request garbage collection
        System.out.println("\nREQUESTING GARBAGE COLLECTION:");
        System.gc();
        
        // Comparison Table
        System.out.println("\nCOMPARISON TABLE:");
        System.out.println("-".repeat(60));
        System.out.printf("%-20s %-35s%n", "ASPECT", "CONSTRUCTOR vs GC");
        System.out.println("-".repeat(60));
        System.out.printf("%-20s %-35s%n", "Purpose", "Creation vs Cleanup");
        System.out.printf("%-20s %-35s%n", "Invocation", "Manual ('new') vs Automatic");
        System.out.printf("%-20s %-35s%n", "Control", "We control vs JVM controls");
        System.out.printf("%-20s %-35s%n", "Memory", "Allocates vs Reclaims");
        System.out.printf("%-20s %-35s%n", "Call once?", "Yes vs Maybe (multiple)");
        System.out.printf("%-20s %-35s%n", "Can be forced?", "Yes ('new') vs No");
        System.out.println("-".repeat(60));
        
        System.out.println("\nKEY INSIGHT: C++ has destructors (manual),");
        System.out.println("   Java has garbage collection (automatic).");
        System.out.println("   Let JVM handle memory while you focus on logic!");
        System.out.println("=".repeat(60));
    }
}