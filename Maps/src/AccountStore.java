import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class AccountStore {

    private final HashMap<Integer, Account> accounts = new HashMap<>();

    public void addOrUpdate(int accountNumber, Account account) {
        accounts.put(accountNumber, account);
    }

    public Account get(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public int size() {
        return accounts.size();
    }

    public Map<Integer, Account> asMap() {
        return Collections.unmodifiableMap(accounts);
    }
}

