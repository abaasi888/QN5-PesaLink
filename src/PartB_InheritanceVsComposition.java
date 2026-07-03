import java.util.*;

public class PartB_InheritanceVsComposition {
    
    // ============================================
    // PROBLEMATIC DESIGN - Deep Inheritance
    // ============================================
    
    static class NotifierBase {
        protected String config;
        public NotifierBase(String config) { this.config = config; }
        public void notify(String msg) { System.out.println("Notifying: " + msg); }
    }
    
    static class SmsNotifier extends NotifierBase {
        public SmsNotifier() { super("SMS"); }
        @Override
        public void notify(String msg) { System.out.println("SMS: " + msg); }
    }
    
    static class EmailNotifier extends NotifierBase {
        public EmailNotifier() { super("Email"); }
        @Override
        public void notify(String msg) { System.out.println("Email: " + msg); }
    }
    
    static class SmsEmailNotifier extends SmsNotifier {
        public void notifyBoth(String msg) {
            super.notify(msg);
            new EmailNotifier().notify(msg);
        }
    }
    // Class explosion continues...
    
    // ============================================
    // SOLUTION - Composition (Plugin Pattern)
    // ============================================
    
    interface NotificationPlugin {
        void send(String message);
    }
    
    static class SmsPlugin implements NotificationPlugin {
        @Override
        public void send(String message) {
            System.out.println("SMS CHANNEL: " + message);
        }
    }
    
    static class EmailPlugin implements NotificationPlugin {
        @Override
        public void send(String message) {
            System.out.println("EMAIL CHANNEL: " + message);
        }
    }
    
    static class PushPlugin implements NotificationPlugin {
        @Override
        public void send(String message) {
            System.out.println("PUSH NOTIFICATION: " + message);
        }
    }
    
    static class WhatsAppPlugin implements NotificationPlugin {
        @Override
        public void send(String message) {
            System.out.println("WHATSAPP: " + message);
        }
    }
    
    // Flexible Notifier using Composition
    static class FlexibleNotifier {
        private List<NotificationPlugin> channels;
        
        public FlexibleNotifier() {
            this.channels = new ArrayList<>();
        }
        
        public void addChannel(NotificationPlugin channel) {
            channels.add(channel);
            System.out.printf("Added %s channel%n", channel.getClass().getSimpleName());
        }
        
        public void removeChannel(NotificationPlugin channel) {
            channels.remove(channel);
            System.out.printf("Removed %s channel%n", channel.getClass().getSimpleName());
        }
        
        public void notifyAllChannels(String message) {
            System.out.println("\nSENDING NOTIFICATION TO ALL CHANNELS:");
            System.out.println("Message: " + message);
            System.out.println("-".repeat(40));
            
            for (NotificationPlugin channel : channels) {
                channel.send(message);
            }
            System.out.println("-".repeat(40));
            System.out.printf("Sent to %d channels%n", channels.size());
        }
    }
    
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART B: INHERITANCE PROBLEM vs COMPOSITION SOLUTION");
        System.out.println("========================================\n");
        
        // PROBLEM: Inheritance approach
        System.out.println("PROBLEM: Deep Inheritance");
        System.out.println("-".repeat(50));
        System.out.println("Class hierarchy explodes with combinations:");
        System.out.println("  - SmsNotifier");
        System.out.println("  - EmailNotifier");
        System.out.println("  - SmsEmailNotifier");
        System.out.println("  - SmsPushNotifier");
        System.out.println("  - EmailPushNotifier");
        System.out.println("  - SmsEmailPushNotifier");
        System.out.println("  - SmsWhatsAppNotifier");
        System.out.println("  - EmailWhatsAppNotifier");
        System.out.println("  - SmsEmailWhatsAppNotifier");
        System.out.println("  - ... and more!");
        System.out.println("\nWARNING: New channel = exponential class growth!");
        System.out.println("WARNING: Cannot change channels at runtime!");
        System.out.println("WARNING: Code needs recompilation for changes!");
        
        // SOLUTION: Composition approach
        System.out.println("\nSOLUTION: Composition (Plugin Pattern)");
        System.out.println("-".repeat(50));
        
        FlexibleNotifier notifier = new FlexibleNotifier();
        
        System.out.println("\nBuilding notification system dynamically:");
        notifier.addChannel(new SmsPlugin());
        notifier.addChannel(new EmailPlugin());
        notifier.addChannel(new WhatsAppPlugin());
        
        notifier.notifyAllChannels("Your balance is low: UGX 5,000");
        
        System.out.println("\nChanging channels at runtime:");
        notifier.removeChannel(new EmailPlugin());
        notifier.addChannel(new PushPlugin());
        
        notifier.notifyAllChannels("Token loaded successfully!");
        
        System.out.println("\nWHY COMPOSITION WINS:");
        System.out.println("  - No class explosion");
        System.out.println("  - Runtime flexibility");
        System.out.println("  - Easy to add new channels");
        System.out.println("  - No recompilation needed");
        System.out.println("  - Single Responsibility Principle");
        System.out.println("  - Open/Closed Principle");
        System.out.println("=".repeat(50));
    }
}