package Chapter_4_Methods.Java5_JavaRecursion;



public class RecursionPractice3_Substraction {

    public static int substraction(int start, int end) {
        if (end > start) {
            return end - substraction(start, end - 1);
        } else {
            return end;
        }
    }

    public static void main(String[] args) {
        int result = substraction(4, 10);
        System.out.println(result);
    }
}

//10 - (9 - (8 - (7 - (6 - (5 - (4)))))
//  -> 5 - 4 = 1
//  -> 6 - 1 = 5
//  -> 7 - 5 = 2
//  -> 8 - 2 = 6
//  -> 9 - 6 = 3
//  -> 10 - 3 = 7