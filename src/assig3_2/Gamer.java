package assig3_2;

public class Gamer extends Thread {
    private int goodFlipsCounter = 0;
    private GamePlay gamePlay;

    public Gamer(GamePlay gamePlay) {
        this.gamePlay = gamePlay;
    }

    public void play() {
        try {
            while (!isInterrupted() && gamePlay.getNumOfRounds() <= 10) {
                if (gamePlay.flipCoin() == 1) {
                    goodFlipsCounter++;
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            return;
        }
    }

    @Override
    public void run() {
        play();
    }

    public int getScore() {
        return goodFlipsCounter;
    }
}
