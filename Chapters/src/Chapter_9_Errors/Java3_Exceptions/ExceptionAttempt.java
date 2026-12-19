package Chapter_9_Errors.Java3_Exceptions;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionAttempt {
    public static void main(String[] args) {
        Scanner inputSomething = new Scanner(System.in);
        System.out.print("Enter a number of your choice: ");

        if (!inputSomething.hasNextInt()) {
            throw new InputMismatchException("Buddy you have to type in a number");
        } else {
            int choice = inputSomething.nextInt();
            System.out.println("You chose " + choice);


        }
    }
}

//More exception types at: https://www.w3schools.com/java/java_ref_errors.asp