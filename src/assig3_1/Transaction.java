package assig3_1;

public class Transaction implements Runnable{
    private Account a1, a2;
    private double amount;
    public Transaction(Account a1, Account a2, double amount) {
        this.a1 = a1;
        this.a2 = a2;
        this.amount = amount;
    }
    @Override
    public void run() {
        while(!a1.transfer(a2, amount));
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println(Thread.currentThread().getName()+
                " is finished!");
    }
}