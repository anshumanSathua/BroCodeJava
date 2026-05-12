import java.util.Scanner;
import java.util.Random;

public class Main {
    static Random random = new Random();
    public static void main(String[] args){
        int numberOfDice, roll;
        int total = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of dice to roll: ");
        numberOfDice = scanner.nextInt();

        if(numberOfDice > 0) {
           for( int i = 0; i < numberOfDice; i++) {
                roll = dieRoll();
                System.out.println("current roll is: " + roll);
                printDie(roll);
                total += roll;
            }
            System.out.println("total is " + total);
        }else{
            System.out.println("Invalid input");
        }

        scanner.close();

    }

    static int dieRoll(){
        return random.nextInt(1, 7);
    }
    static void printDie(int dice){
        String dice1 = """
                 ----------
                |          |
                |          |
                |     ●    |
                |          |
                |          |
                 ----------
                """;
        String dice2 = """
                 ----------
                |   ●      |
                |          |
                |          |
                |          |
                |        ● |
                 ----------
                """;
        String dice3 = """
                 ----------
                |  ●       |
                |          |
                |     ●    |
                |          |
                |        ● |
                 ----------
                """;
        String dice4 = """
                 ----------
                |          |
                |  ●    ●  |
                |          |
                |  ●    ●  |
                |          |
                 ----------
                """;
        String dice5 = """
                 ----------
                |  ●     ● |
                |          |
                |     ●    |
                |          |
                |  ●     ● |
                 ----------
                """;
        String dice6 = """
                 ----------
                |          |
                |  ●  ●  ● |
                |          |
                |  ●  ●  ● |
                |          |
                 ----------
                """;
        switch (dice){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
        }
    }
}
