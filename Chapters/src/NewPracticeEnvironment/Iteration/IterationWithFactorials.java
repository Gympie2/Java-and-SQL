package NewPracticeEnvironment.Iteration;

public class IterationWithFactorials {
    public static void main(String[] args) {

        int number = 5;
        long result = 1;

        for (int multiplier = 1; multiplier <= number; multiplier++) {
            result = result * multiplier;
        }

        System.out.println(result);
    }
}


//The recursion version says:
//"Wait until the smaller factorials return, then multiply back up."
//The iteration version says:
//"Start at 1 and build the answer upward."