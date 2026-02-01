import java.util.*;
@SuppressWarnings("resource")

public class Rock_Paper_Scissor {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        String[] choices={"rock", "paper", "scissor"};
        String playerChoice;
        String computerChoice;
        String playAgain="yes";

        do {
            System.out.print("Enter your move (rock, paper, scissor): ");
            playerChoice=scanner.nextLine().toLowerCase();

            if(!playerChoice.equals("rock")&&
               !playerChoice.equals("paper")&&
               !playerChoice.equals("scissor")){
                System.out.println("Invalid Choice");
                continue;
            }

            computerChoice=choices[random.nextInt(0,3)];
            System.out.println("Computer choice: "+computerChoice);

            if(playerChoice.equals(computerChoice)){
                System.out.println("It's a tie!");
            }
            else if((playerChoice.equals("rock")&&computerChoice.equals("scissors"))||
                    (playerChoice.equals("paper")&&computerChoice.equals("rock"))||
                    (playerChoice.equals("scissor")&&computerChoice.equals("paper"))){
                System.out.println("You won!");
            }
            else{
                System.out.println("You lose!");
            }

            System.out.print("Play Again (yes/no): ");
            playAgain=scanner.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
    }
}
