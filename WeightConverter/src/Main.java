import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        double weight;
        int option;

        Scanner scanner = new Scanner(System.in);

        System.out.println("------------Weight Converter-----------");
        System.out.println("Choose option 1 to convert kg to lb or 2 to convert lb to kg");
        System.out.print("Choose option: ");
        option = scanner.nextInt();

        if(option == 1){
            System.out.print("Enter your weight in kgs: ");
            weight = scanner.nextDouble();
            System.out.printf("The weight is %.2f lbs\n", weight*2.205);
        }else if(option == 2){
            System.out.print("Enter your weight in lbs: ");
            weight = scanner.nextDouble();
            System.out.printf("The weight is %.2f kgs\n", weight/2.205);
        }else{
            System.out.println("Please enter a valid unit!");
        }

        System.out.println("--------------Bye-----------");

        scanner.close();
    }
}
