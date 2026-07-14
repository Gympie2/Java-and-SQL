package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionTestWithBiggerNumbers {

    public static int substractionBothWays(int start, int end) {
        if (end > start) {
            return end - substractionBothWays(start, end - 1);
        } else if (end < start) {
            return end - substractionBothWays(start, end + 1);
        } else {
            return end;
        }
    }

    public static void main(String[] args) {

        int result = substractionBothWays(2, 1000);
        System.out.println(result);
    }
}

