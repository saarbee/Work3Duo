package assig3_1;/*

אין בדיקות תקינות לכמות המשיכה ביחס לכמות הכסף בחשבון (אפשר להגיע למינוס)
אין שחרור מנעולים במטודות withdraw/deposit
יש בעיות אטומיות - הפעולה Transfer לא נועלת את שני החשבונות בזמן שהיא מבצעת שינוים
יש סיכון לdeadlock - אם שני חשבונות ינסו להפעיל מתודה שנועלת מנעול, שניהם לא יצליחו להתקדם
יש סיכון גם ל starvation - אם לא נקבע סדר פעולות תהליכון אחד יכול להשאר בלי משאבים
יש סיכון להתקע עם מנעולים עדיין נעולים, אם לא נשחרר כמות שווה לכמות שנעלנו (בגלל חוסר אטומיות בפעולות הנעילה שחרור)

 */


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
public class Account {
    private double balance;
    private int id;
    private Lock lock = new ReentrantLock();
    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }
    private boolean withdraw(double amount) {
        if((balance-amount) < 0 || amount <= 0)
            return false;
            balance = balance - amount;
            return true;
    }
    private boolean deposit(double amount) {
// Some work like accessing the database
                balance = balance + amount;
                return true;
    }
    public boolean transfer(Account dest, double amount) {
        if(this == dest)
            return false;

        Account first;
        Account second;
        first = this;
        second = dest;
        if (first.id > second.id){
            Account temp;
            temp = first;
            first = second;
            second = temp;
        }

        if (first.lock.tryLock()) {
            if(second.lock.tryLock()){
                try {
                        if(withdraw(amount)) {
                           if (dest.deposit(amount)){
                               return true;
                        }}
                } finally {
                    second.lock.unlock();
                    first.lock.unlock();
                }

            } else {
                    first.lock.unlock();
            }
        }
        return false;
    }
}