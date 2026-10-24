package Chapter_4_Methods.Java2_MethodParameters;

public class CodeChallenge4 {
    static void welcomeMessageForUser(String name) {
        System.out.println("Welcome to Java, " + name);
    }
    public static void main(String[] args) {

        welcomeMessageForUser("Bob");
    }
}
