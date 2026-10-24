package Chapter_5_OOP.Java2_ClassesAndObjects;

class Car {
    String component1 = "Brake";
    String component2 = "Wheels";
    String component3 = "Steering Wheel";
    public boolean isRunning = false;

    public boolean igniteEngine() {
        System.out.println("The engine is ignited");
        isRunning = true;
        return isRunning;
    }

    public boolean carIsRunning(boolean isRunning) {
        if (isRunning) {
            System.out.println("The engine is on");
        } else {
            System.out.println("The engine is off");
        }
        return isRunning;
    }
}

public class CodeChallenge {
    public static void main(String[] args) {
        /*Car carComponent1 = new Car();
        Car carComponent2 = new Car();
        Car carComponent3 = new Car();
        System.out.println(carComponent1.component1);
        System.out.println(carComponent2.component2);
        System.out.println(carComponent3.component3);
        carComponent1.igniteEngine();
        System.out.println(carComponent2.isRunning);
        carComponent2.igniteEngine();*/
        Car car1 = new Car();
        car1.igniteEngine();
        System.out.println("The car is " + car1.isRunning);
        car1.carIsRunning(car1.igniteEngine());
    }
}

//the class is the group such as fruits, motor vehicles, sky and so on. and the objects are the mangoes and bananas for fruits, ford and volvo for motor vehicles and clouds and wind for the sky or anything related and inside of the group.