package Chapter_4_Methods.Java2_MethodParameters;

public class CodeChallenge {
    static void ageChecker(int age) {

        if (age < 18) {
            System.out.println("You are too young!");
        } else {
            System.out.println("You are good to go!");
        }
    }
    public static void main(String[] args) {
        ageChecker(19);
    }
}
