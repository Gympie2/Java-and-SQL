package Chapter_4_Methods.Java2_MethodParameters;

public class CodeChallenge2 {

    static void nameAndAge(String firstName, int age) {
        System.out.println(firstName + " is " + age);
    }
    public static void main(String[] args) {
        nameAndAge("Liam", 25);
        nameAndAge("Abigail", 21);
        nameAndAge("Julian", 19);

    }
}
