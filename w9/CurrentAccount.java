package w9;


/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends BankAccount
{
    protected double overdraftLimit;

    public CurrentAccount(int accountNumber, String accountHolderName, int balance, double overdraftLimit){
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit= overdraftLimit;
    }

    boolean withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println(amount + " withdrawn. Current Balance: " + balance);
            return true;
        } else {
            System.out.println("Withdrawal denied! Exceeds overdraft limit.");
            return false;
        }
    }
}