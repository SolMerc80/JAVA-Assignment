import java.io.File;
import java.io.IOException;

public class AccountTest {

    public static void main(String[] args) {
        Account acc1 = new Account("Alice", 1000);
        Account acc2 = new Account("Bob", 500);

        acc1.Deposit(1500);
        acc1.Withdraw(3000);

        acc2.Deposit(200);
        acc2.Withdraw(-234);

        System.out.println("Alice's Balance: " + acc1.Get_Balance());
        System.out.println("Bob's Balance: " + acc2.Get_Balance());
    }
}
