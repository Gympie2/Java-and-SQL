package CreativeProjects.ProjectsForChapter4;

public class Methods {

    static void cardHolderInfo(long cardNumber, int cvc) {
        System.out.println("Your card number is: " + cardNumber);
        System.out.println("Your CVC is: " + cvc);
    }
    public static void main(String[] args) {
        cardHolderInfo(95934573, 568);
    }
}

//had to remember how methods work (yes unfortunately)
//Next time I want to make a more interactive use out of methods since I know they can do more
