package w9;


/**
 * Write a description of class SavingsAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingsAccount extends BankAccount
{
    private double interestRate;
    public SavingsAccount(int accountNumber, String accountHolderName, 
                         int balance, double interestRate) {
        super(accountNumber,accountHolderName,balance);
        this.interestRate = interestRate;
    }
    public double calculateInterest() {
        double interest = super.getBalance() * interestRate / 100;
        return interest;
    }
}