
import java.util.*;
import java.util.concurrent.*;

public class PartC_Singleton {
    
    /**
     * GATEWAY CONFIG - "The One and Only"
     * Singleton pattern with lazy initialization
     */
    static final class GatewayConfig {
        // Volatile for thread safety
        private static volatile GatewayConfig INSTANCE;
        
        private final Map<String, String> settings;
        private final long creationTimestamp;
        private int configurationVersion;
        
        // Private constructor - prevents instantiation
        private GatewayConfig() {
            this.settings = new ConcurrentHashMap<>();
            this.creationTimestamp = System.currentTimeMillis();
            this.configurationVersion = 1;
            loadDefaultConfigurations();
            System.out.println("GatewayConfig instance created (version " + configurationVersion + ")");
        }
        
        // Lazy initialization with double-checked locking
        public static GatewayConfig getInstance() {
            if (INSTANCE == null) {
                synchronized (GatewayConfig.class) {
                    if (INSTANCE == null) {
                        INSTANCE = new GatewayConfig();
                    }
                }
            }
            return INSTANCE;
        }
        
        private void loadDefaultConfigurations() {
            settings.put("sms.gateway.url", "https://api.smsgateway.com/v1");
            settings.put("sms.gateway.apiKey", "sms-default-key-2026");
            settings.put("email.smtp.host", "smtp.gmail.com");
            settings.put("email.smtp.port", "587");
            settings.put("email.username", "pesalink@notifications.com");
            settings.put("push.endpoint", "https://fcm.googleapis.com/fcm/send");
            settings.put("push.apiKey", "push-default-key-2026");
            settings.put("whatsapp.api.url", "https://graph.facebook.com/v18.0");
            settings.put("whatsapp.phone.id", "default-phone-id");
            settings.put("app.environment", "production");
            settings.put("app.version", "2.1.0");
            settings.put("notification.retry.count", "3");
            settings.put("notification.timeout.seconds", "30");
        }
        
        public String getSetting(String key) {
            return settings.get(key);
        }
        
        public String getSetting(String key, String defaultValue) {
            return settings.getOrDefault(key, defaultValue);
        }
        
        public void updateSetting(String key, String value) {
            settings.put(key, value);
            configurationVersion++;
            System.out.printf("Setting updated: %s = %s (version %d)%n", 
                             key, value, configurationVersion);
        }
        
        public void printAllSettings() {
            System.out.println("\nGATEWAY CONFIGURATION SETTINGS:");
            System.out.println("-".repeat(50));
            settings.forEach((key, value) -> {
                System.out.printf("  %-30s: %s%n", key, value);
            });
            System.out.printf("  %-30s: %d%n", "Configuration Version", configurationVersion);
            System.out.printf("  %-30s: %s%n", "Created", new Date(creationTimestamp));
            System.out.println("-".repeat(50));
        }
        
        @Override
        protected Object clone() throws CloneNotSupportedException {
            throw new CloneNotSupportedException("Cannot clone a singleton!");
        }
    }
    
    /**
     * WHY FINAL? - The Guardian's Explanation
     */
    static class SingletonPhilosophy {
        public static void explain() {
            System.out.println("\nWHY GATEWAYCONFIG MUST BE FINAL:");
            System.out.println("=".repeat(60));
            
            System.out.println("\nREASON 1: Prevent Subclassing");
            System.out.println("-".repeat(40));
            System.out.println("A subclass could override getInstance() to return multiple instances");
            
            System.out.println("\nREASON 2: Maintain Thread Safety");
            System.out.println("-".repeat(40));
            System.out.println("A subclass could introduce unsynchronized initialization");
            
            System.out.println("\nREASON 3: Protection from Reflection");
            System.out.println("-".repeat(40));
            System.out.println("Final reduces attack surface and shows developer intent");
            
            System.out.println("\nREASON 4: Performance Optimization");
            System.out.println("-".repeat(40));
            System.out.println("Final classes can be optimized by JVM for method inlining");
            
            System.out.println("\nCONCLUSION:");
            System.out.println("-".repeat(40));
            System.out.println("Making GatewayConfig final is ESSENTIAL because:");
            System.out.println("  - Guarantees single instance");
            System.out.println("  - Prevents broken inheritance");
            System.out.println("  - Secures configuration integrity");
            System.out.println("  - Signals clear design intent");
            System.out.println("  - Enables JVM optimizations");
            System.out.println("=".repeat(60));
        }
    }
    
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART C: SINGLETON PATTERN");
        System.out.println("The One and Only Configuration");
        System.out.println("========================================\n");
        
        // Get the singleton instance
        GatewayConfig config1 = GatewayConfig.getInstance();
        GatewayConfig config2 = GatewayConfig.getInstance();
        
        // Prove they are the same
        System.out.println("PROVING SINGLETON:");
        System.out.printf("config1 == config2: %s%n", (config1 == config2));
        System.out.printf("config1.hashCode(): %d%n", config1.hashCode());
        System.out.printf("config2.hashCode(): %d%n", config2.hashCode());
        
        // Update from one reference
        config1.updateSetting("app.environment", "testing");
        config1.updateSetting("notification.retry.count", "5");
        
        // Read from other reference
        System.out.println("\nREADING FROM BOTH REFERENCES:");
        System.out.printf("config1 env: %s%n", config1.getSetting("app.environment"));
        System.out.printf("config2 env: %s%n", config2.getSetting("app.environment"));
        
        // Show all settings
        config1.printAllSettings();
        
        // Explain final
        SingletonPhilosophy.explain();
        
        // Verify cannot clone
        try {
            GatewayConfig clone = (GatewayConfig) config1.clone();
            System.out.println("Cloning attempted but failed!");
        } catch (CloneNotSupportedException e) {
            System.out.println("Clone prevented as designed!");
        }
        System.out.println("=".repeat(60));
    }
}