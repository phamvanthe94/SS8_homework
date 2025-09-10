package SS8_ex04;

public class BankAccount implements IBank {
    private String accountId;
    private double balance;
    private String username;
    private String phoneNumber;

    public BankAccount(String accountId, String username, String phoneNumber) {
        this.accountId = accountId;
        this.balance = balance;
        this.username = username;
        this.phoneNumber = phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public BankAccount() {
        super();
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(username + " đã nạp " + amount + "vào tài khoản");
        } else {
            System.err.println("Số tiền phải nạp phải lớn hơn 0");
        }

    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(username + " đã rút " + amount + "từ tài khoản");
        } else {
            System.err.println("Rút tiền thất bại ! Số dư không đủ !");
        }
    }

    public void displayBalance() {
        System.out.println("Số dư tài khoản của " + username + ":" + balance);
    }
}
