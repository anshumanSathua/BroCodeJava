import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        int principalAmount, timesCompounded, years;
        double interestRate;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        principalAmount = scanner.nextInt();

        System.out.print("Enter interest rate: ");
        interestRate = scanner.nextDouble()/100.0;

        System.out.print("Enter the number of times interest is compounded per year: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the number of years: ");
        years = scanner.nextInt();

        double totalAmount = principalAmount * Math.pow(1 + interestRate/timesCompounded, timesCompounded*years);
        double totalInterest = totalAmount - principalAmount;

        System.out.println("--------------Compound Interest Calculator-----------------");
        System.out.println("Principal Amount: "+principalAmount);
        System.out.println("Interest Rate: "+interestRate);
        System.out.println("Interest compounded per year: "+timesCompounded);
        System.out.println("Time in years: "+years);
        System.out.printf("Total interest earned %.2f Rs\n",totalInterest);
        System.out.printf("Total amount earned %.2f Rs\n",totalAmount);
        System.out.println("-----------------------------------------------------------");

        scanner.close();
    }
}
