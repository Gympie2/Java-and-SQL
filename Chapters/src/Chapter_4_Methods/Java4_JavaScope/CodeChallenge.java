package Chapter_4_Methods.Java4_JavaScope;

public class CodeChallenge {
    public static void main(String[] args) {

        for (int i = 0; i < 3; i++) {
            System.out.println("Loop 1: " + i);
        }

        for (int i = 0; i < 2; i++) {
            System.out.println("Loop 2: " + i);
        }
    }
}

//You can safely reuse the same variable name (i, j, etc.) in different loops in the same method: