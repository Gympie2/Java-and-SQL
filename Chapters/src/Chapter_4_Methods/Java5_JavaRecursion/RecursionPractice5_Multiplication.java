package Chapter_4_Methods.Java5_JavaRecursion;

public class RecursionPractice5_Multiplication {

    public static int multiplication(int number, int times) {
        if (times == 1) {
            return number;
        } else {
            return number + multiplication(number, times - 1);
        }
    }

    public static void main(String[] args) {
        int result = multiplication(5, 4);
        System.out.println(result);
    }
}

//there is no formula here. the first number which is 5 in our example gets added the amount of times, 4 in our example until it reaches one.
//or in other words, 5 + 5 + 5 + 5 or 5 x 4
//it goes the same for (4, 329) or any other number, which would mean 4 +... 329 times, which would mean 4 x 329

