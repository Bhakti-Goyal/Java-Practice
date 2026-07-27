import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        // Creating a HashMap with Integer key and Account value
        // Key = Account number
        // Value = Account object

        HashMap<Integer, Account> accounts = new HashMap<>();


        // Adding 5 accounts
        accounts.put(1, new Account("Alice", 5000));
        accounts.put(2, new Account("Bob", 2500));
        accounts.put(3, new Account("Charlie", 7500));
        accounts.put(4, new Account("David", 1000));
        accounts.put(5, new Account("Emma", 6000));


        // Print size of map
        System.out.println("Number of accounts: " + accounts.size());


        // Add a new account with key 3
        // This will replace the old account with account number 3

        accounts.put(3, new Account("Michael", 9000));


        // Print size after updating account 3
        System.out.println("Number of accounts after update: "
                + accounts.size());


        // Print account with key 3

        System.out.println("Account number 3 details:");
        System.out.println(accounts.get(3));

    }
}


// Account class

class Account {

    private String name;
    private double balance;


    public Account(String name, double balance) {

        this.name = name;
        this.balance = balance;

    }


    public String getName() {
        return name;
    }


    public double getBalance() {
        return balance;
    }


    @Override
    public String toString() {

        return "Account{name='" + name +
                "', balance=$" + balance + "}";

    }
}