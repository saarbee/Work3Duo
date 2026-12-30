package assig3_2;

public class Judge extends Thread {
    private GamePlay gamePlay;

    public Judge(GamePlay gamePlay) {
       this.gamePlay = gamePlay;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                gamePlay.makeCoinAvail(false);
                Thread.sleep(1000);
                gamePlay.makeCoinAvail(true);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            return;
        }
    }
}
