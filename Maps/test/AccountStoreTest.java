public class AccountStoreTest {

    public static void runAll(TestRunner runner) {
        testAddNewAccountIncreasesSize(runner);
        testReplacingExistingAccountKeepsSize(runner);
        testGetReturnsUpdatedAccount(runner);
        testGetMissingAccountReturnsNull(runner);
    }

    private static void testAddNewAccountIncreasesSize(TestRunner runner) {
        AccountStore store = new AccountStore();

        store.addOrUpdate(1, new Account("Alice", 5000));

        runner.assertEquals(1, store.size(), "size should increase after first insert");
    }

    private static void testReplacingExistingAccountKeepsSize(TestRunner runner) {
        AccountStore store = new AccountStore();

        store.addOrUpdate(3, new Account("Charlie", 7500));
        store.addOrUpdate(3, new Account("Michael", 9000));

        runner.assertEquals(1, store.size(), "size should not change when replacing same key");
    }

    private static void testGetReturnsUpdatedAccount(TestRunner runner) {
        AccountStore store = new AccountStore();

        store.addOrUpdate(3, new Account("Charlie", 7500));
        store.addOrUpdate(3, new Account("Michael", 9000));

        Account account = store.get(3);
        runner.assertEquals("Michael", account.getName(), "name should reflect replacement");
        runner.assertEquals(9000.0, account.getBalance(), "balance should reflect replacement");
    }

    private static void testGetMissingAccountReturnsNull(TestRunner runner) {
        AccountStore store = new AccountStore();

        runner.assertEquals(null, store.get(99), "missing key should return null");
    }
}

