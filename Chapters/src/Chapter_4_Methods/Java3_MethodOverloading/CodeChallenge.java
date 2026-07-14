package Chapter_4_Methods.Java3_MethodOverloading;

public class CodeChallenge {

    static int myMethod(int x, int y) {
        return x + y;
    }

    static double myMethod(double x, double y) {
        return x + y;
    }

    public static void main(String[] args) {

        int myNum1 = myMethod(8, 3);
        double myNum2 = myMethod(8, 3);
        System.out.println("int: " + myNum1);
        System.out.println("double: " + myNum2);
    }
}

//Note: Multiple methods can have the same name as long as the number and/or type of parameters are different. (meaning changing int to double or float and so on)