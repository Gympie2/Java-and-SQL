package Chapter_8_OOP.Java5_UserInput;
import java.util.Scanner;



public class HalfAssedLoginSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your username: ");
        String typedUserName = input.nextLine();

        System.out.println("Enter your password: ");
        String typedPassword = input.nextLine();

        System.out.println("Repeat Password: ");
        String typedRepeatPassword = input.nextLine();

        User user = User.JOHNNY;

        if (!typedPassword.equals(typedRepeatPassword)) {
            System.out.println("Passwords do not match");
            return;

        } else if (typedUserName.equals(user.getUserName()) && typedPassword.equals(typedRepeatPassword)) {
            System.out.println("You have successfully logged in as " + user.getUserName() + "!");

        } else {
            System.out.println("Wrong username or password");
        }
    }
}

//had to struggle a bit with this one but it eventually worked out.
//it's not a loop so it doesn't go infinitely until something validates or locks you out, but it's still something.
//Over all not bad, I just wanna try to make it even better in the future, obviously