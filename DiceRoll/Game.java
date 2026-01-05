
package DiceRoll;

public class Game {      //controls game flow; each player take turns and the winner is decided here
    private Player player1;
    private Player player2;

    public Game(Player player1, Player player2){
        this.player1 = player1;
        this.player2 = player2;
    }
    public void start() throws InterruptedException {
        System.out.println("===========================================");
        System.out.println("\n\uD83C\uDFB2Welcome to the ultimate Dice duel!\uD83C\uDFB2");
        System.out.println("===========================================");
        Thread.sleep(1000);

        //player 1 rolls
        player1.rollDice();
        Thread.sleep(1000);

        //player 2 roll
        player2.rollDice();
        Thread.sleep(1000);

        displayResult();

    }
    public void displayResult() throws InterruptedException{
        int Score1 = player1.getTotalScore();
        int Score2 = player2.getTotalScore();

        System.out.println("===RESULT===");
        Thread.sleep(800);



        if (Score1 > Score2) {
            System.out.println("===" + player1.getName()+ "\uD83C\uDF89! wins the game!===  (" + Score1 + " vs " + Score2 + ")");
            Thread.sleep(400);
            System.out.println("Player 1 is on FIRE!, Someone call the dice police");

            System.out.println("Even the dice bowed down to you!");
            System.out.println("\nplayer1  sighs...'ouch! Maybe next time'");

        } else if (Score2 > Score1) {
            System.out.println("==="+ player2.getName()+ "uD83C\uDF89=== (" + Score2 + " vs " + Score1 + ")");
            Thread.sleep(400);
            System.out.println("player1 on FIRE!, Someone call the dice police");

            System.out.println("Even the dice bowed down to you!");
            System.out.println("\nPlayer 2 sighs...'ouch! Maybe next time'");

        } else {
            System.out.println("it's a Draw! both rolled " + Score1 + "!");
            System.out.println("Even the dice couldn’t pick a favorite!");
        }
        Thread.sleep(1000);
        System.out.println("\n \uD83D\uDCABTHANKS FOR PLAYING THE GAME!\uD83D\uDCAB ");
    }
}


