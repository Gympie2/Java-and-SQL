package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice4_Substraction {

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

        int result = substractionBothWays(2, 20);
        System.out.println(result);
    }
}

//20 - (19 - (18 - (17 - (16 - (15 - (14 - (13 - (12 - (11 - (10 - (9 - (8 - (7 - (6 - (5 - (4 - (3 - (2))))))))))))))))))
//3 - 2 = 1
//4 - 1 = 3
//5 - 3 = 2
//6 - 2 = 4
//7 - 4 = 3
//8 - 3 = 5
//9 - 5 = 4
//10 - 4 = 6
//11 - 6 = 5
//12 - 5 = 7
//13 - 7 = 6
//14 - 6 = 8
//15 - 8 = 7
//16 - 7 = 9
//17 - 9 = 8
//18 - 8 = 10
//19 - 10 = 9
//20 - 9 = 11

//IMPROVED FORMULA:
//20 - 2 + 1 = 19 (19 numbers in total).
//19 is an odd number which makes there be 9 pairs + 1 leftover
//so: 9 x 1 + 2 (leftover was 2)
//= 9 + 2 = 11

//the reason 2 is the leftover is due to the 9 pairs that would go like this:
//(20 - 19) + (18 - 17) + (16 - 15) + (14 - 13) + (12 - 11) + (10 - 9) + (8 - 7) + (6 - 5) + (4 - 3) + 2
//2 is left out of the pairs since the number of pairs is odd, going from LEFT to RIGHT.

//the reason we do 9 x 1 is due to the fact that each substraction equals 1, like 20 - 19.