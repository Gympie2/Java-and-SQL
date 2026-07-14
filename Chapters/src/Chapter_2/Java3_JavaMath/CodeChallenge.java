package Chapter_2.Java3_JavaMath;

public class CodeChallenge {
    public static void main(String[] args) {

        String mycalc = "The following will be: found the max value and min value, square root, absolute, power of/to, rounded, opposite of rounded, floored and random input\n";

        int x = 544;
        int y = 342;

        System.out.println(mycalc);
        System.out.println("X integer value = " + x);
        System.out.println("Y integer value = " + y);

        System.out.println("Max: " + Math.max(x, y));
        System.out.println("Min: " + Math.min(x, y));
        System.out.println("Square root of x: " + Math.sqrt(x));
        System.out.println("Absolute of y: " + Math.abs(y));
        System.out.println("Power (x^y): " + Math.pow(x, y));
        System.out.println("Rounded y: " + Math.round(y));
        System.out.println("Ceil of x: " + Math.ceil(x));
        System.out.println("Floor of x: " + Math.floor(x));

        int randomNum = (int)(Math.random() * 501); // 0 to 500
        System.out.println("Random number: " + randomNum);

    }
}

/*

- Math.max() - can be used to find the highest value of x and y
- Math.min() - can be used to find the lowest value of x and y
- Math.sqrt() - returns the square root of x
- Math.abs() - returns the absolute (positive) value of x
- Math.pow() - returns the value of x raised to the power of y
- Math.round() - rounds to the nearest integer
- Math.ceil() - rounds up (returns the smallest integer greater than or equal to x)
- Math.floor() - rounds down (returns the largest integer less than or equal to x)
- Math.random() - returns a random number between 0.0 (inclusive), and 1.0 (exclusive)

 */