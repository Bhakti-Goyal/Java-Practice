import java.util.ArrayList;
import java.util.List;

public class TestAccount {
    public static void main(String[] args) {
        Account account = new Account();
        account.setName("sid");
        account.setBalance(1000000.0);
        System.out.println("Account name: " + account.getName());
        System.out.println("Account balance: " + account.getBalance());
        Account.setInterestRate(0.05);
        account.addInterest();
        System.out.println(account.getName() + " has a balance of " + account.getBalance() + " after adding interest.");
        Account account2 = new Account("John", 5000.0, Account.AccountType.SAVINGS);
        System.out.println("Account name: " + account2.getName());
        System.out.println("Account balance: " + account2.getBalance());


        Account arr[]=new Account[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=new Account();
            arr[i].setName("Account"+(i+1));
            arr[i].setBalance(100.0*(i+1));
            arr[i].setAccountType(Account.AccountType.CHECKING);
        }
        for(int i=0;i<arr.length;i++){
            System.out.println("Account name: " + arr[i].getName());
            System.out.println("Account balance: " + arr[i].getBalance());
        }
        for(int i=0;i<arr.length;i++){
            System.out.println("Balance is " + arr[i].getBalance());
            arr[i].addInterest();
            System.out.println("Balance after adding interest is " + arr[i].getBalance());
        }
        // System.out.print(account.withdraw());
        // System.out.print(account.withdraw(50000000.0));
        // try {
        //     Account account3 = new Account("Fingers", 1000.0, Account.AccountType.CHECKING);
        // } catch (DoggyNameException e) {
        //     System.out.println(e.getMessage());
        // }
        List<Account> accounts = new ArrayList<>();
        try {
            accounts.add(new Account("Alice", 1000.0, Account.AccountType.CHECKING));
            accounts.add(new Account("Bob", 2000.0, Account.AccountType.SAVINGS));
            accounts.add(new Account("Charlie", 3000.0, Account.AccountType.CREDIT_CARD));
        } catch (DoggyNameException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Alice's account: " + accounts.get(0).getName() + ", balance: " + accounts.get(0).getBalance() + ", type: " + accounts.get(0).getAccountType());
        accounts.get(0).toString();
        try {
            accounts.add(
            new Account("Fingers", 500.0, Account.AccountType.CHECKING)
        );
        }
        catch(DoggyNameException e) {
            System.out.println(e.getMessage());
        }
    
    }   
    
}
