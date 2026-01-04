package w9;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    protected int accountNumber;
    protected String accountHolderName;
    protected int balance;
    
    public BankAccount(int accountNumber, String accountHolderName, int balance){
    this.accountNumber=accountNumber;
    this.accountHolderName=accountHolderName;
    this.balance=balance;
    } 
    public void deposit(double Amount){
        if(Amount>0){
        System.out.println("Deposit is : " + Amount);
        System.out.println("new balance is : " + balance);
    } 
    else {
        System.out.println("not valid");
    }
        }
    public double getBalance(){
        return balance;
    }
    public void displayAmountInfo(){
        System.out.println("amount number is: " + accountNumber);
        System.out.println("Account holder is: " + accountHolderName);
        System.out.println("current balance is : " + balance);
    }
    }
