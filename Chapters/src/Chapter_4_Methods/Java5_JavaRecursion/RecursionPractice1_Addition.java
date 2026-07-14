package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice1_Addition {

    public static int sum(int start, int end) {
        if (end > start) {
            return end + sum(start, end - 1);
        } else {
            return end;
        }
    }

    public static void main(String[] args) {
        int result = sum(6, 11);
        System.out.println(result);
    }
}

//6 x (6 + 11) / 2 =
// 6 x 17 / 2
// 3 x 17
// == 51
//this only works because it's adding a straight sequence of consecutive numbers (step = 1)

//factorials don't work, Fibonacci doesn't work, skipping numbers such as sum(n) = n + sum(n - 2) which gives 10 + 8 + 6 + 4 + 2
//this formula only works on addition, other sequences have different formulas