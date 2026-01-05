
package DiceRoll;
public class Player {
    private String name;
    private Dice dice;   // each player
    private int totalScore;

    public Player(String name, Dice dice) {
        this.name = name;
        this.dice = dice;     // link dice object with player
        this.totalScore = 0;
    }

    //roll two dice together with short pause
    public void rollDice() throws InterruptedException {
        int roll1 = dice.roll();
        Thread.sleep(600);
        int roll2 = dice.roll();

        totalScore = roll1 + roll2;
        displayRoll(roll1, roll2);
        System.out.println("total Score :" + totalScore);
        System.out.println("\n");
    }

    public void displayRoll(int roll1, int roll2) {
        System.out.println("\n===" + name + " rolls the dice! ===");
        //print dice faces side by side
        String dice1 = dice.getDiceFace(roll1);
        String dice2 = dice.getDiceFace(roll2);

        // Split each dice string into lines
        String[] dice1Lines = dice1.split("\n");
        String[] dice2Lines = dice2.split("\n");

        for (int i = 0; i < dice1Lines.length; i++) {
            System.out.println(dice1Lines[i]+ "  " + dice2Lines[i]);
        }
        System.out.println("================================\n");
    }
    public String getName(){
        return name;
    }
    public int getTotalScore(){
        return totalScore;
    }
    public void resetScore(){
        this.totalScore = 0;
    }
}
