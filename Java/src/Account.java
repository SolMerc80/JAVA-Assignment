import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Account extends Bank {

    public Account(String account_name, double initial_balance) {
        super(account_name, initial_balance);
    }

    @Override
    public void Deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(account_name + " deposited: " + amount);
            transactions(("Deposited: " + amount));
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    @Override
    public void Withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(account_name + " withdrew: " + amount);
            transactions("Withdrew: " + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    @Override
    public double Get_Balance() {
        return balance;
    }


    public void transactions(String message) {
        try {
            // Get the working directory
            String workingDir = System.getProperty("user.dir");
            File file = new File(workingDir, "Bank.txt");


            try (FileWriter file_write = new FileWriter(file, true);
                 PrintWriter print_write = new PrintWriter(file_write)) {
                print_write.println(account_name + " - " + message);
            }

            System.out.println("Transaction recorded in: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
