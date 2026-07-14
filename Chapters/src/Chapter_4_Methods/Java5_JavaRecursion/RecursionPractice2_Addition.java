package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice2_Addition {

    public static int skipSum(int start, int end) {
        if (end > start) {
            return end + skipSum(start, end - 2);
        } else {
            return end;
        }
    }

    public static void main(String[] args) {
        int result = skipSum(2, 20);
        System.out.println(result);
    }
}

//This still works even though it's skipping 2 numbers because IT'S CONSTANT (arithmetic sequence)
// so the following still works:
// n x (2 + 20) / 2
//count the numbers from 20 to 2: 20 + 18 + 16 + 14 + 12 + 10 + 8 + 6 + 4 + 2.
// 10 x (2 + 20) / 2
// 10 x 22 / 2
//5 x 22
// = 110
// you can also do 22 / 2 to equal 11 and then proceed with 10 x 11. it still equals 110