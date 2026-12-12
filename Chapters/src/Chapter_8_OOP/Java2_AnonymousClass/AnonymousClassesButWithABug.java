package Chapter_8_OOP.Java2_AnonymousClass;

class Cricket {
    public void BugSound() {
        System.out.println();
    }
}

interface FlyingAction {
    void FlyingSound();
}

public class AnonymousClassesButWithABug {
    public static void main(String[] args) {

        System.out.println("\nA Crickets makes the sounds: \n");

        Cricket aNormalCricket = new Cricket() {
            public void BugSound() {
                System.out.println("trik");
            }
        };

        FlyingAction flyingFly = new FlyingAction() {
            public void FlyingSound() {
                System.out.println("Bzz, Bzz");
            }
        };

        aNormalCricket.BugSound();
        flyingFly.FlyingSound();
    }
}
