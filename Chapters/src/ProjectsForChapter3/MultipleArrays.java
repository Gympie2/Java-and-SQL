package ProjectsForChapter3;
import java.util.Arrays;
import java.util.Scanner;

public class MultipleArrays {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);

        System.out.println("\n");

        int[][] moreGrids =
                {
                        {1, 2, 3, 4, 5},
                        {6, 7, 8, 9, 10},
                        {11, 12, 13, 14, 15},
                        {16, 17, 18, 19, 20},
                };

        System.out.println(moreGrids[3][4]);
        }
    }

// played a bit with arrays and went over them again
//What I'd like to add is: Make a possible scanner (I've tried and struggled) to have user input, then create an attribute that reads the input
//and prints out a respective array value
//Overall I barely knew what I was doing, so this needs much more practice