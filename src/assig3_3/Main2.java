package assig3_3;
import assig3_1.Account;
import assig3_1.Transaction;

public class Main2 {
    public static void main(String[] args) {
        Account a1 = new Account(1, 1000);
        Account a2 = new Account(2, 1000);
        Thread t1 = new Thread(new Transaction(a1,a2,20),"trans-1");
        Thread t2 = new Thread(new Transaction(a2,a1,20),"trans-2");
        t1.start();
        t2.start();
    }
}