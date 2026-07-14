package NewPracticeEnvironment.Recursion;

public class RecursionAdditionPractice {

    public static int addition(int start, int end) {
        if (end > start) {
            return end + addition( start, end - 1);
        } else {
            return end;
        }
    }

    public static void main(String[] args) {

        System.out.println("first change. test");
    }
}
