class BankAccount
{

    private double balance; // Cannot be accessed directly outside this class

    public void deposit(double amount)
    {
        if (amount > 0)
        {
            balance += amount;
        }
    }

    public double getBalance()
    {
        return balance;
    }
}

public class Encapsulation2
{

    public static void main(String[] args)
    {

        BankAccount account = new BankAccount();

        account.deposit(500);
        account.deposit(250);

        System.out.println("Balance: " + account.getBalance());
    }
}