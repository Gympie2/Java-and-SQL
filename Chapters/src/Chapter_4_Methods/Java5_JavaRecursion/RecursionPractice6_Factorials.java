package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice6_Factorials {

    public static int factorial(int number) {

        if (number == 1) {
            return 1;
        } else {
            return number * factorial(number - 1);
        }
    }

    public static void main(String[] args) {
        int result = factorial(5);
        System.out.println(result);
    }
}

//here it simply returns 5 * (4 * (3 * (2 * factorial(1))));
//then it goes backwards:
//factorial(1) = 1
//factorial(2) = 2 * 1 = 2
//factorial(3) = 3 * 2 = 6
//factorial(4) = 4 * 6 = 24
//factorial(5) = 5 * 24 = 120

//or simply put, it's just until the number reaches the specified limit, in our case 1, meaning it does factorials until it reaches 1, hence (5 x 4 x 3 x 2 x 1)