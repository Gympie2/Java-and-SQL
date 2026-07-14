package Chapter_1.Java4_Variables;

public class Step1_Variables {
    public static void main(String[] args) {
        //types of variables:
        /*
        String - stores text, such as "Hello". String values are surrounded by double quotes
        int - stores integers (whole numbers), without decimals, such as 123 or -123
        float - stores floating point numbers, with decimals, such as 19.99 or -19.99
        char - stores single characters, such as 'a' or 'B'. Char values are surrounded by single quotes
        boolean - stores values with two states: true or false
        */

        /*
        To create a variable in Java, you need to:
        Choose a type (like int or String)
        Give the variable a name (like x, age, or name)
        Optionally assign it a value using =
         */

        //type variableName = value;
        String example = "Hello";
        System.out.println(example);

        System.out.println("======================");

        int myAge = 2244;
        System.out.println("My age is: " + myAge);

        System.out.println("======================");

        //values can also be assigned later:
        String example2;
        example2 = "Hello number two";
        System.out.println(example2);

        System.out.println("======================");

        //Note that if you assign a new value to an existing variable, it will overwrite the previous value:
        int numbers = 15;
        numbers = 2;
        System.out.println(numbers);

        //If you don't want others (or yourself) to overwrite existing values, use the final keyword (this will declare the variable as "final" or "constant", which means unchangeable and read-only):
        final String finalString = "FinalStringUnchangeable";
        //finalString = "FinalStringUnchangeable"; //error since the value of the string cannot be changed. put "//" before finalString to see the normal code

        //examples of the other variables:
        int myNum = 5;
        float myFloatNum = 5.99f;
        char myLetter = 'D';
        boolean myBool = true;
        String myText = "Hello";
        System.out.println(); //Here enter the names of the respective variables if you wish to see their output
    }
}

//Link to respective course: https://www.w3schools.com/java/java_variables.asp