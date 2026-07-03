

import java.util.*;

public class PartD_GenericsImmutability {
    
    /**
     * The Generic List with Immutability Protection
     */
    static final class SecureTxnList<T> {
        private final List<T> transactions;
        private final long creationTimestamp;
        private final int maxSize;
        
        @SafeVarargs
        public SecureTxnList(T... items) {
            this.transactions = new ArrayList<>(Arrays.asList(items));
            this.creationTimestamp = System.currentTimeMillis();
            this.maxSize = 1000;
            System.out.printf("Created SecureTxnList with %d items%n", items.length);
        }
        
        public SecureTxnList(Collection<T> items) {
            // Defensive copy - IMMUTABILITY GUARANTEE
            this.transactions = new ArrayList<>(items);
            this.creationTimestamp = System.currentTimeMillis();
            this.maxSize = 1000;
            System.out.printf("Created SecureTxnList from collection with %d items%n", 
                             transactions.size());
        }
        
        // Return unmodifiable view - PREVENTS MODIFICATION
        public List<T> getTransactions() {
            return Collections.unmodifiableList(transactions);
        }
        
        public int size() { return transactions.size(); }
        public boolean isEmpty() { return transactions.isEmpty(); }
        public T get(int index) { return transactions.get(index); }
        
        // Immutable operations - return new list
        public SecureTxnList<T> addItem(T item) {
            List<T> newList = new ArrayList<>(transactions);
            newList.add(item);
            return new SecureTxnList<>(newList);
        }
        
        public SecureTxnList<T> removeItem(T item) {
            List<T> newList = new ArrayList<>(transactions);
            newList.remove(item);
            return new SecureTxnList<>(newList);
        }
        
        public void printTransactions() {
            System.out.println("\nTRANSACTION LIST:");
            System.out.println("-".repeat(40));
            System.out.printf("  Size: %d%n", transactions.size());
            System.out.println("  Items:");
            for (int i = 0; i < transactions.size(); i++) {
                System.out.printf("    [%d] %s%n", i + 1, transactions.get(i));
            }
            System.out.println("-".repeat(40));
        }
    }
    
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART D: GENERICS AND IMMUTABILITY");
        System.out.println("The Type-Safe List");
        System.out.println("========================================\n");
        
        // PROBLEM: Without defensive copying
        System.out.println("PROBLEM: Breaking Immutability");
        System.out.println("-".repeat(40));
        
        List<String> mutableList = new ArrayList<>();
        mutableList.add("Transaction 1");
        mutableList.add("Transaction 2");
        
        // Bad implementation - direct reference
        class BadTxnList<T> {
            private final List<T> items;
            public BadTxnList(List<T> items) {
                this.items = items; // Direct reference - DANGEROUS!
            }
            public List<T> getItems() {
                return items; // Direct reference - can be modified!
            }
        }
        
        BadTxnList<String> badList = new BadTxnList<>(mutableList);
        System.out.println("Original list: " + mutableList);
        System.out.println("BadList items: " + badList.getItems());
        
        // Modify original list - BREAKS IMMUTABILITY!
        mutableList.add("Transaction 3");
        System.out.println("\nAfter modifying original list:");
        System.out.println("Original list: " + mutableList);
        System.out.println("BadList items: " + badList.getItems());
        System.out.println("IMMUTABILITY BROKEN! Internal list was modified!");
        
        // SOLUTION: With defensive copying
        System.out.println("\nSOLUTION: Protecting Immutability");
        System.out.println("-".repeat(40));
        
        List<String> safeList = new ArrayList<>();
        safeList.add("Transaction A");
        safeList.add("Transaction B");
        
        SecureTxnList<String> secureList = new SecureTxnList<>(safeList);
        System.out.println("Original list: " + safeList);
        System.out.println("SecureList items: " + secureList.getTransactions());
        
        // Modify original list
        safeList.add("Transaction C");
        System.out.println("\nAfter modifying original list:");
        System.out.println("Original list: " + safeList);
        System.out.println("SecureList items: " + secureList.getTransactions());
        System.out.println("IMMUTABILITY PRESERVED! Internal list is safe!");
        
        // Try to modify returned list
        System.out.println("\nTrying to modify returned list:");
        try {
            secureList.getTransactions().add("Transaction X");
        } catch (UnsupportedOperationException e) {
            System.out.println("IMMUTABILITY PROTECTED!");
            System.out.println("Cannot modify unmodifiable list!");
        }
        
        System.out.println("\nKEY LESSONS:");
        System.out.println("-".repeat(40));
        System.out.println("1. Always use defensive copying in constructors");
        System.out.println("2. Return unmodifiable views from getters");
        System.out.println("3. Use final fields for reference integrity");
        System.out.println("4. Provide immutable transformation methods");
        System.out.println("5. Document immutability guarantees");
        System.out.println("=".repeat(50));
    }
}