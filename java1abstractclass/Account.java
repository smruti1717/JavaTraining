package java1abstractclass;

abstract class Account {

    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // concrete method
    void deposit(double amt) {
        balance += amt;
        System.out.println("Deposit successful");
    }

    abstract void withdraw(double amt);
}