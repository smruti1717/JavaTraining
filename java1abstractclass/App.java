package java1abstractclass;

public class App {

    public static void main(String[] args) {

        Account acc1 = new CorporateAccount("Samruddhi", 50000);


        acc1.deposit(5000);

        acc1.withdraw(10000);


        System.out.println("Name: " + acc1.name);
        System.out.println("Balance: " + acc1.balance);
    }
}