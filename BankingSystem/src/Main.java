import java.util.Scanner;

public class Main {
    static Scanner scanner =  new Scanner(System.in);
    public static void main(String[] args){
        double balance = 10000;
        double amount;
        int option;
        boolean isRunning = true;



        while(isRunning){
            showMenu();
            System.out.print("Please select an option: ");
            option = scanner.nextInt();
            switch (option){
                case 1->{
                    balance = deposit(balance);
                    System.out.println("Your balance is $"+balance);
                }
                case 2->{
                    balance = withdraw(balance);
                    System.out.println("Your balance is $"+balance);
                }
                case 3-> checkBalance(balance);
                case 4-> {
                    System.out.println("Thank you for using our bank!");
                    isRunning = false;
                }
                default -> System.out.println("Invalid option");
            }
        }


        scanner.close();
    }

    static void showMenu(){
        System.out.println("===========Banking System===========");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
    }
    static double deposit(double balance){
        System.out.print("Enter the amount to deposit: ");
        double amount = scanner.nextDouble();
        if(amount <= 0){
            System.out.println("Invalid amount");
            return  balance;
        }else {
            System.out.println("Deposit amount: " + amount);
            return amount+balance;
        }
    }
    static double withdraw(double balance){
        System.out.print("Enter the amount to withdraw: ");
        double amount = scanner.nextDouble();
        if(amount <= 0){
            System.out.println("Invalid amount");
            return balance;
        } else if (amount > balance) {
            System.out.println("You can't withdraw more than " + balance+" Rs");
            return balance;
        }else {
            System.out.println("withdraw successful");
            return balance-amount;
        }

    }

    static void checkBalance(double balance){
        System.out.println("Your balance is $"+balance);
    }
}
