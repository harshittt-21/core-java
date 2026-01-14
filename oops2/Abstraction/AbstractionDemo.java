package oops2.Abstraction;

public class AbstractionDemo {
    public static void main(String[] args) {
        SavingsAccount savingsaccount = new SavingsAccount("x",0);
        savingsaccount.deposit(1000);

        BankAccount savingsaccount1 = new SavingsAccount("x",0);
        savingsaccount1 = new CurrentAccount("x",0);
        savingsaccount1.deposit(2032);

    }
}
