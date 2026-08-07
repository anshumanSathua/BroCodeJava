//import java.util.Arrays;
//import java.util.Random;
//import java.util.Scanner;
//
//public class Main {
//    private static final Scanner scanner = new Scanner(System.in);
//    private static final Random random = new Random();
//    public static void main(String[] args){
//
//        playGame();
//        scanner.close();
//    }
//
//    static int takeBet(int balance){
//
//        while(true){
//            System.out.print("Enter the amount you want to bet: ");
//            int betAmount = scanner.nextInt();
//            if(betAmount <= 0 || betAmount > balance){
//                System.out.println("Invalid amount try again");
//            }else {
//                return betAmount;
//            }
//        }
//
//
//    }
//
//    static int[] spinAndDisplay(){
//        String[] symbols = {"🍒","🍊","🍋","⭐","🔔","💲"};
//        int[] spinArr = new int[3];
//        for(int i = 0; i < spinArr.length; i++){
//            spinArr[i] = random.nextInt(symbols.length);
//        }
//        System.out.print("|");
//        for (int j : spinArr) {
//            System.out.print(symbols[j]+" | ");
//        }
//        System.out.println();
//        return spinArr;
//    }
//
//    static int calculateReward(int[] spinArr,int betAmount){
//        int[] cleanArr = Arrays.stream(spinArr).distinct().toArray();
//        if(cleanArr.length == 2){
//            return betAmount*5;
//        } else if (cleanArr.length == 1) {
//            System.out.println("JACKPOT 🎉");
//            return betAmount*100;
//        }else {
//            return 0;
//        }
//    }
//
//    static void playGame(){
//
//        int balance = 100;
//        boolean play = true;
//        System.out.println("============-Welcome to the Slot Machine-============");
//        System.out.println("If you get 2 same signs you'll get 5x of your bet amount and " +
//                "\n100x if you hit jackpot that is 3 same signs");
//
//        do{
//            System.out.println("\nBalance: " + balance);
//
//            int betAmount = takeBet(balance);
//            System.out.println("Bet: " + betAmount);
//            balance -= betAmount;
//            System.out.println("Updated balance: " + balance);
//            System.out.println();
//
//            int[] spinArr = spinAndDisplay();
//            int reward = calculateReward(spinArr,betAmount);
//            System.out.println("\nReward: " + reward);
//            balance += reward;
//            System.out.println("Your balance: " + balance);
//            if(balance == 0){
//                System.out.println("You ran out of balance!");
//                System.out.println("Game Over!");
//                break;
//            }
//            play = playAgain();
//        }while(play);
//
//    }
//
//    static boolean playAgain(){
//
//        while (true){
//            System.out.print("Do you want to play again? (y/n):");
//            String playAgain = scanner.next();
//            if(playAgain.equalsIgnoreCase("y")){
//                return true;
//            }else if(playAgain.equalsIgnoreCase("n")){
//                System.out.println("Thanks for playing!");
//                return false;
//            }else {
//                System.out.println("Invalid input try again");
//            }
//        }
//    }
//}



import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private static final String[] SYMBOLS = {"🍒","🍊","🍋","⭐","🔔","💲"};
    public static void main(String[] args){

        playGame();
        scanner.close();
    }

    static int takeBet(int balance){

        while(true){
            System.out.print("Enter the amount you want to bet: ");
            int betAmount = scanner.nextInt();
            if(betAmount <= 0 || betAmount > balance){
                System.out.println("Invalid amount try again");
            }else {
                return betAmount;
            }
        }


    }

    static String[] spinAndDisplay(){
        String[] spinArr = new String[3];
        for(int i = 0; i < spinArr.length; i++){
            spinArr[i] = SYMBOLS[random.nextInt(SYMBOLS.length)];
        }
        System.out.print("|");
        for (String j : spinArr) {
            System.out.print(j+" | ");
        }
        System.out.println();
        return spinArr;
    }

    static int calculateReward(String[] spinArr,int betAmount){

        if(spinArr[0].equals(spinArr[1]) && spinArr[1].equals(spinArr[2])){
            System.out.println("JACKPOT🎉");
            return switch (spinArr[0]){
                case "🍒"->betAmount*5;
                case "🍊"->betAmount*10;
                case "🍋"->betAmount*15;
                case "⭐"->betAmount*20;
                case "🔔"->betAmount*25;
                case "💲"->betAmount*50;
                default -> 0;
            };
        } else if (spinArr[0].equals(spinArr[1])){
            return switch (spinArr[0]){
                case "🍒"->betAmount*2;
                case "🍊"->betAmount*4;
                case "🍋"->betAmount*6;
                case "⭐"->betAmount*8;
                case "🔔"->betAmount*10;
                case "💲"->betAmount*12;
                default -> 0;
            };
        }else if (spinArr[1].equals(spinArr[2]) ){
            return switch (spinArr[1]){
                case "🍒"->betAmount*3;
                case "🍊"->betAmount*5;
                case "🍋"->betAmount*7;
                case "⭐"->betAmount*9;
                case "🔔"->betAmount*11;
                case "💲"->betAmount*13;
                default -> 0;
            };
        }else if(spinArr[0].equals(spinArr[2])){
            return switch (spinArr[0]){
                case "🍒"->betAmount*4;
                case "🍊"->betAmount*7;
                case "🍋"->betAmount*2;
                case "⭐"->betAmount*13;
                case "🔔"->betAmount*9;
                case "💲"->betAmount*15;
                default -> 0;
            };
        }
        return 0;
    }

    static void playGame(){

        int balance = 100;
        boolean play = true;
        System.out.println("============-Welcome to the Slot Machine-============");
        System.out.println("If you get 2 same signs you'll get 5x of your bet amount and " +
                "\n100x if you hit jackpot that is 3 same signs");

        do{
            System.out.println("\nBalance: " + balance);

            int betAmount = takeBet(balance);
            System.out.println("Bet: " + betAmount);
            balance -= betAmount;
            System.out.println("Updated balance: " + balance);
            System.out.println();

            String[] spinArr = spinAndDisplay();
            int reward = calculateReward(spinArr,betAmount);
            System.out.println("\nReward: " + reward);
            balance += reward;
            System.out.println("Your balance: " + balance);
            if(balance == 0){
                System.out.println("You ran out of balance!");
                System.out.println("Game Over!");
                break;
            }
            play = playAgain();
        }while(play);

    }

    static boolean playAgain(){

        while (true){
            System.out.print("Do you want to play again? (y/n):");
            String playAgain = scanner.next();
            if(playAgain.equalsIgnoreCase("y")){
                return true;
            }else if(playAgain.equalsIgnoreCase("n")){
                System.out.println("Thanks for playing!");
                return false;
            }else {
                System.out.println("Invalid input try again");
            }
        }
    }
}
