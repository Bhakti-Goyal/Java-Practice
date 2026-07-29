import java.util.Map;

public class Main {

    public static void main(String[] args) {
        AccountStore accounts = new AccountStore();

        accounts.addOrUpdate(1, new Account("Alice", 5000));
        accounts.addOrUpdate(2, new Account("Bob", 2500));
        accounts.addOrUpdate(3, new Account("Charlie", 7500));
        accounts.addOrUpdate(4, new Account("David", 1000));
        accounts.addOrUpdate(5, new Account("Emma", 6000));

        System.out.println("Number of accounts: " + accounts.size());

        // Replacing key 3 should not change map size.
        accounts.addOrUpdate(3, new Account("Michael", 9000));

        System.out.println("Number of accounts after update: " + accounts.size());

        System.out.println("Account number 3 details:");
        System.out.println(accounts.get(3));

        // Optional: show everything for quick manual verification.
        for (Map.Entry<Integer, Account> entry : accounts.asMap().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}