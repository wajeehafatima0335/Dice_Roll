
package DiceRoll;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Dice dice = new Dice(6);

        Player player1 = new Player("player1", dice);
        Player player2 = new Player("player2", dice);


        Game game = new Game(player1, player2);
        game.start();

    }
}