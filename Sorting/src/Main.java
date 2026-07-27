import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        // -------------------------------
        // Part 1: Sorting Strings
        // -------------------------------

        ArrayList<String> participants = new ArrayList<>();

        participants.add("Bhakti");
        participants.add("Aarav");
        participants.add("Zoya");
        participants.add("Rahul");
        participants.add("Maya");
        participants.add("John");
        participants.add("Emily");
        participants.add("David");
        participants.add("Sophia");
        participants.add("Alex");

        Collections.sort(participants);

        System.out.println("Sorted Participants:");

        for (String name : participants) {
            System.out.println(name);
        }


        // -------------------------------
        // Part 2: Sorting Accounts
        // -------------------------------

        ArrayList<Account> accounts = new ArrayList<>();

        accounts.add(new Account("Alice", 5000));
        accounts.add(new Account("Bob", 2500));
        accounts.add(new Account("Charlie", 7500));
        accounts.add(new Account("David", 1000));
        accounts.add(new Account("Emma", 6000));


        System.out.println("\nBefore Sorting Accounts:");

        for (Account account : accounts) {
            System.out.println(account);
        }


        // Sort accounts using Comparable
        Collections.sort(accounts);


        System.out.println("\nAfter Sorting Accounts by Balance:");

        for (Account account : accounts) {
            System.out.println(account);
        }

    }
}


// Account class implementing Comparable

class Account implements Comparable<Account> {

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
    public int compareTo(Account other) {

        // Sort by balance (ascending)
        return Double.compare(this.balance, other.balance);

    }


    @Override
    public String toString() {

        return "Account{name='" + name +
                "', balance=$" + balance + "}";

    }
}