package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice7_Division {

    public static int division(int number, int divisor) {
        if (number < divisor) {
            return 0;
        } else {
            return 1 + division(number - divisor, divisor);
        }
    }
    public static void main(String[] args) {
        int result = division(20, 3);
        System.out.println(result);
    }
}

//division works through repeated subtraction, counting how many times the divisor can be subtracted until number < divisor

/*
division(20, 3) -> 1 + division(17, 3)
division(17, 3) -> 1 + division(14, 3)
division(14, 3) -> 1 + division(11, 3)
division(11, 3) -> 1 + division(8, 3)
division(8, 3)  -> 1 + division(5, 3)
division(5, 3)  -> 1 + division(2, 3)
*/

//returning backwards:

/*division(2, 3)  = 0
division(5, 3)  = 1 + 0 = 1
division(8, 3)  = 1 + 1 = 2
division(11, 3) = 1 + 2 = 3
division(14, 3) = 1 + 3 = 4
division(17, 3) = 1 + 4 = 5
division(20, 3) = 1 + 5 = 6
*/

//the base case is reached -> division(2, 3) -> 0

//20 / 3 = 6 with remainder 2