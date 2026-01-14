package oops2.Abstraction;

abstract public class BankAccount {
    private String accountNumber;
    private double balance;

    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public void getAccountNumber(){
        System.out.println(accountNumber);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public BankAccount(String accountNumber,double balance){
        this.accountNumber = accountNumber;
        this.balance=balance;
    }
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
}
