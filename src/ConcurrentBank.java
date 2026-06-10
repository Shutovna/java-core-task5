import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


public class ConcurrentBank {
    private final AtomicInteger nextId = new AtomicInteger(1);
    private final List<BankAccount> accounts = Collections.synchronizedList(new ArrayList<>());

    public BankAccount createAccount(int initialBalance) {
        int id = nextId.getAndIncrement();
        BankAccount account = new BankAccount(id, initialBalance);
        accounts.add(account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, int amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Аккаунт не должен быть null");
        }
        if (from == to) {
            return;
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }

        BankAccount firstLock = from.getId() < to.getId() ? from : to;
        BankAccount secondLock = from.getId() < to.getId() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                from.withdraw(amount);
                to.deposit(amount);
            }
        }
    }

    public int getTotalBalance() {
        int total = 0;
        synchronized (accounts) {
            for (BankAccount account : accounts) {
                total += account.getBalance();
            }
        }
        return total;
    }
}