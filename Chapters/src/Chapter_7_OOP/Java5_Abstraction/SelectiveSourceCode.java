package Chapter_7_OOP.Java5_Abstraction;

import java.sql.SQLOutput;

abstract class cantSeeThisFromTheOutside {

    public abstract void imCodeThatCantBeSeen();
    public void iThinkImCodeThatCanBeSeenBecauseImNotAbstract() {
        System.out.println("\nI chose to be seen in this output");
    }
}

class selectiveVisuals extends cantSeeThisFromTheOutside {
    public void imCodeThatCantBeSeen() {
        System.out.println("My source code can't be seen (normally, but obviously the code is in front of your very eyes)");
    }
}

public class SelectiveSourceCode {
    public static void main(String[] args) {
        selectiveVisuals choice = new selectiveVisuals();
        choice.iThinkImCodeThatCanBeSeenBecauseImNotAbstract();
        choice.imCodeThatCantBeSeen();
    }
}

//Seeing the way things interact with using abstraction is fun stuff
//Also very good in future projects (security-wise)