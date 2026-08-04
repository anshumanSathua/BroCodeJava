import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {

        boolean play = true;

        do {
            playGame();
            play = playAgain();
        }while (play);

        scanner.close();
    }

    static void welcome(String[] choiceArr){
        System.out.println("*********<Welcome to Rock-Paper-Scissor Game>*********\n");
        System.out.print("Choose: \n");
        for(int i = 0; i < choiceArr.length; i++){
            System.out.println((i + 1) + ". " + choiceArr[i]);
        }
    }

    static String playerChoice(){
        while (true) {
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("Rock") ||
                    choice.equalsIgnoreCase("Paper") ||
                    choice.equalsIgnoreCase("Scissor")) {
                System.out.println("\nYou chose: " + choice);
                return choice;
            }

            System.out.println("Invalid choice. Try again.");
        }
    }


    static String computerChoice(String[] choiceArr){
        int randomNumber = random.nextInt(choiceArr.length);
        String computerChoice = choiceArr[randomNumber];
        System.out.println("Computer chose: " + computerChoice);
        return computerChoice;
    }

    static void determineResult(String playerChoice, String computerChoice){
        if(playerChoice.equalsIgnoreCase(computerChoice)){
            System.out.println("\nDraw");
        } else if (playerChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("Scissor") ||
                   playerChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Rock") ||
                   playerChoice.equalsIgnoreCase("Scissor") && computerChoice.equalsIgnoreCase("Paper")) {
            System.out.println("\nYou Win!");
        }else {
            System.out.println("\nYou Lose!");
        }

    }

    static void playGame(){
        String[] choiceArr = {"Rock", "Paper", "Scissor"};
        welcome(choiceArr);
        String playerChoice = playerChoice();
        String computerChoice = computerChoice(choiceArr);
        determineResult(playerChoice, computerChoice);
    }

    static boolean playAgain(){
        while (true) {
            System.out.print("\nDo you want to play again? (Y/N): ");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("N")) {
                System.out.println("Thanks for playing!");
                return false;
            } else if (choice.equalsIgnoreCase("Y")) {
                return true;
            }else  {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

}
