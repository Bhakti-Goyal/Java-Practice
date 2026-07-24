public class Account {
    private String name;
    private Double balance;
    static double interestRate=0.1;
    public enum AccountType {
        CHECKING, SAVINGS, CREDIT_CARD
    }
    private AccountType accountType;

    public static void setInterestRate(double rate){
        interestRate=rate;
    }
    public static double getInterestRate(){
        return interestRate;
    }
    public Account(String name, Double balance, AccountType accountType) throws DoggyNameException {
        if (name.equals("Fingers")) {
            throw new DoggyNameException();
        } 
        this.name = name;
        this.balance = balance;
        this.accountType = accountType;
    }
    public Account(){
        this.name = "";
        this.balance = 50.0;
        this.accountType = AccountType.CHECKING;
    }
    public void setName(String name) throws DoggyNameException {
        if (name.equals("Fingers")) {
            throw new DoggyNameException();
        }
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setBalance(Double balance) {
        this.balance = balance;
    }
    public Double getBalance() {
        return balance;
    }
    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }
    public AccountType getAccountType() {
        return accountType;
    }
    public void addInterest() {
        balance += balance * interestRate;
    }
    public boolean withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient funds");
            return false;
        } else{
            balance-=amount;
            return true;
        }
    }
    public boolean withdraw(){
        if (this.balance < 20) {
            System.out.println("Insufficient funds");
            this.balance=this.balance-20;
            return false;
        } else {
            return true;
        }
    }
    // Create a toString method. Using IntelliJ you can right click and choose source / generate. Using VSCode, right click and choose SourceAction. Include all the non-static class level fields.
    @Override
    public String toString() {
        return "Account{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", accountType=" + accountType +
                '}';
    }

    // Create a hashcode method and an equals method. Include all the non-static class level fields.
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + (balance != null ? balance.hashCode() : 0);
        result = 31 * result + (accountType != null ? accountType.hashCode() : 0);
        return result;
    }
    public boolean equals(Object obj) {
        Account account = (Account) obj;

        if(this.name!=null || account.name!=null){
            if(!this.name.equals(account.name)){
                return false;
            }
        } else if(this.name==null && account.name==null){
            return true;
        } else{
            return false;
        }
        if(this.accountType!=null || account.accountType!=null){
            if(!this.accountType.equals(account.accountType)){
                return false;
            }
        } else if(this.accountType==null && account.accountType==null){
            return true;
        } else{
            return false;
        }
        return this.balance != null ? this.balance.equals(account.balance) : account.balance == null;
    }


    
}

