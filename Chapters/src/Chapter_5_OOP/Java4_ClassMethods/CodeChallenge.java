package Chapter_5_OOP.Java4_ClassMethods;

public class CodeChallenge {

    public void fullThrottle() {
        System.out.println("The car is going as fast as it can!");
    }

    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed + " km/h");
    }

    public static void main(String[] args) {
        CodeChallenge myCar = new CodeChallenge();
        myCar.fullThrottle();
        myCar.speed(185);
    }
}
