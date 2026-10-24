package Chapter_3.Java5_ArraysSTANDINGFORIMPROVEMENT;

public class CodeChallenge {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3};
        System.out.println(numbers[0]);

        System.out.println("\n===========================\n");

        int[][] twogrids = {

                {1, 2, 3},  /*this is grid 0*/
                {4, 5, 6},  /*this is grid 1*/
                {7, 8, 9}}; /*this is grid 2. The [0] in the box below references the grid, the [2] in the second box below references
                                              the numbers within the grid. every array starts at 0*/

        System.out.println(twogrids[0][2]);

        System.out.println("\n===========================\n");

        String[] people = {"Mathew", "Charlotte", "Juan"};
        System.out.println("The first person we have is " + people[0] + "! Sitting in first place!");
        System.out.println("Sitting in the second place, we have " + people[1] + "!");
        System.out.println("And on the third spot sits " + people[2] + "!");

        System.out.println("\nA cheers for " + people[0] + ", " + people[1] + " and " + people[2] + "!");

    }
}

//will improve in the future