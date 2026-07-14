package NewPracticeEnvironment.Iteration;

public class IterationWithAddition {
    public static void main(String[] args) {
        int number = 10;
        int result = 1;

        for (int sum = 1; sum <= number; sum++) {
            result = sum + result;
        }

        System.out.println(result);
    }
}

//formula is:
//n x (n + 1) / 2
//in our case: 10 x (10 + 1) / 2
//meaning 10 x 11 / 2 = 55
//result = 1 + 55

//this is also called a triangular number pattern