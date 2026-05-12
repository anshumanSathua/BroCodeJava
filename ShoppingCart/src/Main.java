import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String product;
        double price, taxRate, taxAmount, subTotal, total;
        int quantity;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the name of the product: ");
        product = scanner.nextLine();

        System.out.print("Enter the price per each: ");
        price = scanner.nextDouble();

        System.out.print("Enter quantity of the product: ");
        quantity = scanner.nextInt();

        System.out.print("Enter the tax rate: ");
        taxRate = scanner.nextDouble();

        subTotal = price*quantity;
        taxAmount = subTotal*(taxRate/100);
        total = subTotal+taxAmount;

        System.out.println("----------------BILL-------------");
        System.out.println("Bought: "+quantity+" "+product+" s/es");
        System.out.printf("Subtotal: %.2f Rs%n",subTotal);
        System.out.println("GST: "+taxRate+"%");
        System.out.printf("GST Amount: %.2f Rs%n",taxAmount);
        System.out.printf("Total cost: %.2f Rs%n",total);
        System.out.println("---------------------------------");

        scanner.close();
    }
}
