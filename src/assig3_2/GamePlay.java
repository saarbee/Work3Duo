package assig3_2;
import java.util.Random;
public class GamePlay {

    boolean coin_available_;
    int rounds_counter_ = 0;


    public void makeCoinAvail(boolean val){
        coin_available_ = val;
        if(coin_available_){
            notifyAll();
        }
    }


    public int flipCoin(){
        while(!coin_available_){
            try {
                System.out.println(Thread.currentThread().getName() + "is waiting for coin");
                Thread.sleep(10);
            } catch (InterruptedException e) {

               System.out.println(Thread.currentThread().getName() + "is flipping coin");
                coin_available_ = false;
                rounds_counter_++;
                Random rand = new Random();
                int random = rand.nextInt(2);
                return random;
            }
        }
        return 0;
    }
}

