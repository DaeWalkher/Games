package rockpaperscissors;

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        
        int yourScore = 0;
        int computerScore = 0;
        int draws = 0;
        String again;

        System.out.println("=== ROCK PAPER SCISSORS ===");

        while (true) {
            // 1. Ask player
            System.out.print("\nEnter rock, paper, or scissors: ");
            String player = input.nextLine().toLowerCase();

            // Check if input is correct
            if (!player.equals("rock") && !player.equals("paper") && !player.equals("scissors")) {
                System.out.println("Wrong input! Type rock, paper, or scissors.");
                continue; // skip rest and ask again
            }

            // 2. Computer picks (0=rock, 1=paper, 2=scissors)
            int num = random.nextInt(3);
            String computer;
            if (num == 0) computer = "rock";
            else if (num == 1) computer = "paper";
            else computer = "scissors";

            System.out.println("Computer chose: " + computer);

            // 3. Decide winner
            if (player.equals(computer)) {
                System.out.println("Result: DRAW");
                draws++;
            } else if (player.equals("rock") && computer.equals("scissors")) {
                System.out.println("Result: YOU WIN");
                yourScore++;
            } else if (player.equals("paper") && computer.equals("rock")) {
                System.out.println("Result: YOU WIN");
                yourScore++;
            } else if (player.equals("scissors") && computer.equals("paper")) {
                System.out.println("Result: YOU WIN");
                yourScore++;
            } else {
                System.out.println("Result: COMPUTER WINS");
                computerScore++;
            }

            // 4. Show score
            System.out.println("Score -> You: " + yourScore + " | Computer: " + computerScore + " | Draws: " + draws);

            // 5. Play again?
            System.out.print("Play again? (yes/no): ");
            again = input.nextLine();
            if (again.equals("no")) {
                break; // exit loop
            }
        }

        // Final message
        System.out.println("\n=== GAME OVER ===");
        System.out.println("Your wins: " + yourScore);
        System.out.println("Computer wins: " + computerScore);
        System.out.println("Draws: " + draws);
        System.out.println("Thanks for playing!");
    }
}
