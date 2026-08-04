import java.util.Scanner;

public class Main   {
    public static void main(String[] args){

        System.out.println("*************Quiz Game!*************");
        Scanner scanner = new Scanner(System.in);
        int score = 0;
        String answer;

        String[] questions = {"What is the main function of a router ?",
                "Which part of the computer is considered the brain ?",
                "What year was facebook launched ?",
                "Who is known as the father of computer ?",
                "What was the first programing language ?"};

        String[][] options = {{"Storing files", "Encrypting data", "Directing internet traffic", "Managing password"},
                {"CPU", "Hard drive", "RAM", "GPU"},
                {"2000", "2004", "2006", "2008"},
                {"Steve Jobs", "Bill Gates", "Alan Turing", "Charles Babbage"},
                {"Cobol", "C", "Fortran", "Assembly"}};
        String[] optionSerial = {"A", "B", "C", "D"};

        String[] answers = {"C","A","B","D","C"};

        for(int i =0; i<questions.length;i++){
            System.out.println("Question "+(i+1)+":");
            System.out.println(questions[i]);
            System.out.println();
            for(int j=0;j<options[i].length;j++){
                System.out.println(optionSerial[j]+". "+options[i][j]);
            }
            System.out.println();
            System.out.print("Answer: ");
            answer = scanner.nextLine();
            if(answer.equalsIgnoreCase(answers[i])){
                score++;
                System.out.println("Correct!.🥳\n");
            }else {
                System.out.println("Incorrect!🔴\n");
            }
        }

        System.out.println("\n*****************");
        System.out.println("Your score is "+score);
        System.out.println("*****************");

        scanner.close();
    }
}
