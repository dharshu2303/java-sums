class Parent {

    private int balance = 10000;

    private boolean checkBalance(int amount) {
        return amount <= balance;
    }

    public void withdraw(int amount) {

        if (checkBalance(amount)) {
            balance = balance - amount;

            System.out.println("Withdrawn");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        Parent p = new Parent();

        p.withdraw(1000);
    }
}