import java.util.ArrayList;

public class BankAccount {

    private String accNo;
    private String name;
    private double balance;

    ArrayList<String> miniStatement = new ArrayList<>();

    public BankAccount(String accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {

            balance += amount;

            System.out.println("\n\nDeposit successful! ");
            System.out.println("Your current balance is: ₹" + balance);

            miniStatement.add("\n\nDeposited ₹" + amount + " | Bal: ₹" + balance);

        } else {
            System.out.println("\n\nInvalid amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {

                balance -= amount;

                System.out.println("\n\nWithdraw successful!" );
                System.out.println("Your current balance is: ₹" + balance);


                miniStatement.add("\n\nWithdrawn ₹" + amount + " | Bal: ₹" + balance);

            } else {
                System.out.println("\n\nInsufficient balance.");
            }
        } else {
            System.out.println("\n\nInvalid amount.");
        }
    }

    // Mini Statement
    public void showMiniStatement() {
        System.out.println("\n---- Mini Statement ----");
        
        if (miniStatement.isEmpty()) {
            System.out.println("No transactions.");
        } else {
            for (String s : miniStatement) {
                System.out.println(s);
            }
        }
    }
}
