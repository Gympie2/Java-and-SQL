package Chapter_1.Java4_Variables;

public class Step2_Print_Variables {
    public static void main(String[] args) {
        //The println() method is often used to display variables.
        //To combine both text and a variable, use the + character:

        String name = "John";
        System.out.println("Hello " + name);

        //You can also use the + character to add a variable to another variable:

        String firstName = "John ";
        String lastName = "Doe";
        String fullName = firstName + lastName;
        System.out.println(fullName);

        /*
        In Java, the + symbol has two meanings:
        //For text (strings), it joins them together (called concatenation).
        //For numbers, it adds values together.
        For numeric values, the + character works as a mathematical operator (notice that we use int (integer) variables here):
         */

        int x = 5;
        int y = 6;
        System.out.println(x + y); // Print the value of x + y

        //Be careful when combining text and numbers in the same line of code. Without parentheses, Java will treat the numbers as text after the first string:

        int g = 5;
        int f = 6;

        System.out.println("The sum is " + g + f);   // Prints: The sum is 56
        System.out.println("The sum is " + (g + f)); // Prints: The sum is 11

        //In the first line, Java combines "The sum is " with x, creating the string "The sum is 5". Then y is added to that string, so it becomes "The sum is 56".
        //In the second line, the parentheses make sure x + y is calculated first (resulting in 11), so the output is "The sum is 11".


    }
}

//Link to respective course: https://www.w3schools.com/java/java_variables_print.asp