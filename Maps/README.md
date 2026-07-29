# Maps TDD Example

This project refactors the original `HashMap` demo into a testable design:

- `src/Account.java` - account model.
- `src/AccountStore.java` - map operations (`addOrUpdate`, `get`, `size`).
- `src/Main.java` - demo runner.
- `test/AccountStoreTest.java` - behavior tests.
- `test/TestRunner.java` - tiny no-dependency test runner.

## Run tests

```powershell
Set-Location "C:\Users\Administrator\Downloads\Java-Practice-main\Java-Practice-main\Maps"
javac -d out src\*.java test\*.java
java -cp out TestRunner
```

## Run demo

```powershell
Set-Location "C:\Users\Administrator\Downloads\Java-Practice-main\Java-Practice-main\Maps"
java -cp out Main
```

