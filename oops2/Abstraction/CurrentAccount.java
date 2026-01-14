package oops2.Abstraction;

public class CurrentAccount extends BankAccount{
    @Override
    public void deposit(double amount){
        System.out.println("Deposited in current");
    }

    @Override
    public void withdraw(double amount){
        System.out.println("withdrawn from current");
    }

    public CurrentAccount(String accountNumber,double balance){
        super(accountNumber, balance);
    }
}
