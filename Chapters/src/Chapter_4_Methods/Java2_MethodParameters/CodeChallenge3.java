package Chapter_4_Methods.Java2_MethodParameters;


public class CodeChallenge3 {

    static int doubleGame(int firstNumber) {
        return firstNumber * 2;
    }
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("The double of " + i + " is " + doubleGame(i));

        }
    }
}

class easierExercise {
    int additionWithReturn(int x, int y) {
        return x + y;
    }
}

//fun exercise
