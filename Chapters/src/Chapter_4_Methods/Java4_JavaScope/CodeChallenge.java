package Chapter_4_Methods.Java4_JavaScope;

public class CodeChallenge {
    public static void main(String[] args) {

        int x = 5;
        x = 7; //same scope



        for (int h = 0; h <= 23; h++) {
            //System.out.println("Loop 1: " + h);

            for (int m = 0; m <= 59; m++) {
                //System.out.println("Loop 2: " + h + " " + m);

                for (int s = 0; s <= 59; s++) {
                    System.out.println("hours: " + h + " minutes: " + m + " seconds: " + s);
                }
            }
        }

        for (int i = 0; i <= 4; i++) {
            //System.out.println("Loop 2: " + i);
        }
    }
}

//You can safely reuse the same variable name (h, m, etc.) in different loops in the same method
//Variable h runs the same parameter for the loops it takes m to reach the end, hence 0, 0, 0, 0 for h and 0, 1, 2, 3 for m
//Until it reaches line 21, it doesn't increment the h.
//It works exactly like a clock.