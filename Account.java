public class Account {

    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    // Part c)
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds: balance is " + balance + ", requested " + amount);
        }
        balance -= amount;
    }

    public static void main(String[] args) {
        Account account = new Account(5000);
        try {
            account.withdraw(2000);
            System.out.println("Withdrew 2000. Balance: " + account.getBalance());
            account.withdraw(10000); // should fail
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
    }
}