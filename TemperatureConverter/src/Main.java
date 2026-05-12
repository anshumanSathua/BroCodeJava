import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("---------------Temperature Converter------------");
        System.out.print("Enter temperature: ");
        double temperature = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Choose the unit you want to convert(C/F): ");
        String unit = scanner.nextLine();

        double result = unit.equalsIgnoreCase("F")?(temperature*9/5)+32:(temperature-32)*5/9;

        System.out.printf("Converted temperature is %.2f %s",result,unit);
        scanner.close();
    }
}
