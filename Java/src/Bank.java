public abstract class Bank {

    protected String account_name;
    protected double balance;

    public Bank(String account_name, double initial_balance) {
        this.account_name = account_name;
        this.balance = initial_balance;
    }

    public abstract void Withdraw(double amount);

    public abstract void Deposit(double amount);

    public abstract double Get_Balance();
}