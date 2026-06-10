
class BankAccount {
    private final int id;
    private int balance;

    public BankAccount(int id, int initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public synchronized void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        balance += amount;

        System.out.println("Баланс увеличен");
    }

    public synchronized void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        if (balance < amount) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        balance -= amount;

        System.out.println("Баланс уменьшен");
    }

    public synchronized int getBalance() {
        return balance;
    }

    public int getId() {
        return id;
    }
}