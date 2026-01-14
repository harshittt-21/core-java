package oops2.Abstraction;

public class SavingsAccount extends BankAccount{
    @Override
    public void deposit(double amount){
        System.out.println("Deposited");
    }

    @Override
    public void withdraw(double amount){
        System.out.println("withdrawn");
    }

    public SavingsAccount(String accountNumber,double balance){
        super(accountNumber, balance);
        
    }


}
