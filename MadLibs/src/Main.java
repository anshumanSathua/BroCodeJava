import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String name, adjective, place, verb, animal;
        Scanner scanner =  new Scanner(System.in);

        System.out.print("Enter a name: ");
        name = scanner.nextLine();

        System.out.print("Enter an adjective: ");
        adjective = scanner.nextLine();

        System.out.print("Enter a place: ");
        place = scanner.nextLine();

        System.out.print("Enter a verb(ing form): ");
        verb = scanner.nextLine();

        System.out.print("Enter an animal: ");
        animal = scanner.nextLine();

        System.out.println("\nOne Day "+name+" went to the "+place+" with a "+adjective+" "+animal+".");
        System.out.println("Suddenly, they started "+verb+" in front of everyone!");
        System.out.println("It became the funniest day ever.");

        scanner.close();
    }
}

