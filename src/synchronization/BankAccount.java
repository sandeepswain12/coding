package synchronization;

public class BankAccount {
    private int balance = 1000;

    void withdraw(String name, int amount) {
        if (balance >= amount) {
            System.out.println(name + " is withdrawing " + amount);
            balance -= amount;
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println(name + " - Not enough balance!");
        }
    }
// synchronized void withdraw(String name, int amount) {
//    if (balance >= amount) {
//        System.out.println(name + " is withdrawing " + amount);
//        balance -= amount;
//        System.out.println("Remaining balance: " + balance);
//    } else {
//        System.out.println(name + " - Not enough balance!");
//    }
//}
}

 class WithoutSync {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw("User1", 800));
        Thread t2 = new Thread(() -> account.withdraw("User2", 800));

        t1.start();
        t2.start();
    }
}
