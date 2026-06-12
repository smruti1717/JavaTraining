package java1abstractclass;

public class CorporateAccount extends Account {

    CorporateAccount(String name, double balance) {
        super(name, balance);
    }


    @Override
    void withdraw(double amt) {

        if(balance - amt >= 1000) {

            balance -= amt;
            System.out.println("Withdraw successful");

        } else {

            System.out.println("Minimum 1000 must be there");
        }
    }


    @Override
    void deposit(double amt) {

        System.out.println("Corporate account deposit");
        balance += amt;
    }
}