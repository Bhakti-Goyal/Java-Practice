public class TestRunner {

    private int total = 0;
    private int failed = 0;

    public static void main(String[] args) {
        TestRunner runner = new TestRunner();
        AccountStoreTest.runAll(runner);
        runner.printResultAndExit();
    }

    public void assertEquals(Object expected, Object actual, String message) {
        total++;

        if (expected == null && actual == null) {
            return;
        }

        if (expected != null && expected.equals(actual)) {
            return;
        }

        failed++;
        System.out.println("FAIL: " + message + " | expected=" + expected + " actual=" + actual);
    }

    private void printResultAndExit() {
        int passed = total - failed;
        System.out.println("Tests run: " + total + ", Passed: " + passed + ", Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }
}

