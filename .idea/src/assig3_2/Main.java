package assig3_2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GamePlay gamePlay = new GamePlay();
        Gamer player1 = new Gamer(gamePlay);
        Gamer player2 = new Gamer(gamePlay);
        Judge judge = new Judge(gamePlay);

        player1.start();
        player2.start();
        judge.start();

        player1.join();
        player2.join();
        judge.interrupt();

        if (player1.getScore() > player2.getScore()) {
            System.out.println("player 1 wins");
        } else if (player1.getScore() < player2.getScore()) {
            System.out.println("player 2 wins");
        } else {
            System.out.println("its a tie");
        }


    }
}
