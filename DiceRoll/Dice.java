
package DiceRoll;
import java.util.Random;
public class Dice {         // Number of sides (e.g., 6 for a standard dice)
    private int sides;     // Random generator for dice rolls
    private Random random;

    public Dice(int sides) {
        if (sides <= 0) {
            throw new IllegalArgumentException("Dice must have at least one side ");
        }
        this.sides = sides;
        this.random = new Random();
    }
    public String getDiceFace(int value) {
        String[] diceFace = {
                """
        +-------+
        |       |
        |   o   |
        |       |
        +-------+
        """,
                """
        +-------+
        |o      |
        |       |
        |     o |
        +-------+
        """,
                """
       +-------+
       |o      |
       |   o   |
       |      o|
       +-------+
       """,
                """
       +-------+
       | o   o |
       |       |
       | o   o |
       +-------+    
       """,
                """
      +-------+
      |o     o|
      |   o   |
      |o     o|
      +-------+
      """,
                """
     +-------+
     |o     o|
     |o     o|
     |o     o|
     +-------+ 
     """
        };
        return diceFace[value - 1];
    }

    public int getSides() {
        return sides;
    }
    public int roll() throws InterruptedException {
        System.out.println("Rolling the dice...");
        for( int i  = 0; i < 3; i++){ // mimic the rolling motion
            System.out.println(".");
            Thread.sleep(500);
        }
        System.out.println();
        int result = random.nextInt(sides)  + 1;
        System.out.println("Dice shows :" + result);
        return  result;
    }
}


