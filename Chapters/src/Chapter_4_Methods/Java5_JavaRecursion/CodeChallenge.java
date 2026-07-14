package Chapter_4_Methods.Java5_JavaRecursion;

public class CodeChallenge {

    static void countdown(int c) {
        if (c > 0) {
            System.out.print(c + " ");
            countdown(c - 1);
        }
    }

    public static void main(String[] args) {
        countdown(5);
    }
}

/*
A method of defining a sequence of objects,
such as an expression, function, or set,
where some number of initial objects are given
and each successive object is defined in terms of the preceding objects.
The Fibonacci sequence is defined by recursion.
*/