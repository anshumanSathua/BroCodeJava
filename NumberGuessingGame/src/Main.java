import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("---------Number Guessing Game---------");
        System.out.print("Enter lower range: ");
        int minNumber = scanner.nextInt();
        System.out.print("Enter upper range: ");
        int maxNumber = scanner.nextInt();

        int attempt = 0;
        int randomNumber = random.nextInt(minNumber,maxNumber+1);

        System.out.printf("Please enter a number between %d and %d: ", minNumber, maxNumber);
        int guess = scanner.nextInt();
        attempt++;

        do{
            if (guess < minNumber || guess > maxNumber) {
                System.out.printf("Please enter a number between %d and %d: ",minNumber,maxNumber);
            } else if (guess < randomNumber) {
                System.out.print("Your guess is too low, please try again: ");
            } else {
                System.out.print("Your guess is too high, please try again: ");
            }
            guess = scanner.nextInt();
            attempt++;
        }while(guess != randomNumber);

        System.out.println("Random number is: " + randomNumber);
        System.out.println("Yeaaaaaaaaaa you guessed it right and you took "+attempt+" attempts!");

        scanner.close();
    }
}
