package Chapter_6_OOP.Java3_Modifiers;

class Person {
    public String name = "John";   // Public - accessible everywhere
    //private int age = 30;          // Private - only accessible inside this class
}

public class CodeChallenge {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println(p.name);   // Works fine
        //System.out.println(p.age);    // Error: age has private access in Person
    }
}

/* Access Modifiers:
    public
    default (no modifier)
    protected
    private
*/

/* Non-Access Modifiers:
    static
    final
    abstract
 */

/*
For classes, you can use either final or abstract:

Modifier Description
final -The class cannot be inherited by other classes (You will learn more about inheritance in the Inheritance chapter)
abstract -The class cannot be used to create objects (To access an abstract class, it must be inherited from another class. You will learn more about inheritance and abstraction in the Inheritance and Abstraction chapters)

For attributes and methods, you can use the one of the following:

Modifier Description
final - Attributes and methods cannot be overridden/modified
static - Attributes and methods belong to the class, not to objects. This means all objects share the same static attribute, and static methods can be called without creating objects.
abstract - Can only be used in an abstract class, and can only be used on methods. The method does not have a body, for example abstract void run();. The body is provided by the subclass (inherited from). You will learn more about inheritance and abstraction in the Inheritance and Abstraction chapters
transient - Attributes and methods are skipped when serializing the object containing them
synchronized - Methods can only be accessed by one thread at a time
volatile - The value of an attribute is not cached thread-locally, and is always read from the "main memory"
 */