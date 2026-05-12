import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = scanner.nextInt();

        System.out.print("Enter the operator(-,+,*,/,^): ");
        char operator = scanner.next().charAt(0);

        System.out.print("Enter second number: ");
        double secondNumber = scanner.nextInt();

        double result = 0;
        boolean validOperation = true;

        switch (operator){
            case '-'-> result = firstNumber-secondNumber;
            case '+'-> result = firstNumber+secondNumber;
            case '*'-> result = firstNumber*secondNumber;
            case '/'-> {
                if (secondNumber == 0){
                    System.out.println("Cannot divide by zero");
                    validOperation = false;
                }else{
                    result = firstNumber/secondNumber;
                }
            }
            case '^'-> result = Math.pow(firstNumber,secondNumber);
            default ->{
                System.out.println("Invalid operator!");
                validOperation = false;
            }
        };

        if (validOperation){
            System.out.printf("Result is: %.2f\n", result);
        }

        scanner.close();
    }
}
