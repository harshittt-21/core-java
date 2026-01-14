package oops;

public class bank {
    private long accountNumber;
    private double balance;

    public void deposit(double amount){
        if(amount>0){
            System.out.println("deposited "+amount);
            balance=+amount;
        }
        else{
            System.out.println("invalid amt");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            System.out.println("withdrew "+amount);
            balance-=amount;
        }
        else{
            System.out.println("invalid amount or insufficient balance");
        }
    }

    public double getBalance() {
        return balance;
    }


}
