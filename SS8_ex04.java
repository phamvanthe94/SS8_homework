package SS8_ex04;

public class SS8_ex04 {
    public static void main(String[] args) {
        BankAccount accountA = new BankAccount("A001", "Nguyễn Văn A", "0901234567");
        BankAccount accountB = new BankAccount("B001", "Trần Thị B", "0907654321");

        accountA.deposit(1000);
        // Hiển thị số dư ban đầu
        accountA.displayBalance();
        accountB.displayBalance();

        // Chuyển tiền từ A sang B
        double transferAmount = 300;
        System.out.println("\n--- Thực hiện chuyển tiền ---");
        if (accountA.getBalance() >= transferAmount) {
            accountA.withdraw(transferAmount);
            accountB.deposit(transferAmount);
        } else {
            System.out.println("Không đủ tiền để chuyển.");
        }

        // Hiển thị số dư sau khi chuyển
        System.out.println("\n--- Số dư sau chuyển tiền ---");
        accountA.displayBalance();
        accountB.displayBalance();


    }
}
