package assig3_2;
import java.util.Random;
public class GamePlay {
    private boolean _available_coin = true;
    private int _counter_rounds = 0;
    private Random random = new Random();

    public synchronized void makeCoinAvail(boolean val) {
        _available_coin = val;
        if (val) {
            notifyAll();
        }
    }

    public synchronized int flipCoin() throws InterruptedException {
        while (!_available_coin) {
            System.out.println(Thread.currentThread().getName() + " is waiting for coin");
            wait();
        }

        System.out.println(Thread.currentThread().getName() + " is flipping coin");
        _available_coin = false;
        _counter_rounds++;
        int result = random.nextInt(2);
        makeCoinAvail(true);
        return result;
    }

    public synchronized int getNumOfRounds() {
        return _counter_rounds;
    }
}

