package Chapter_5_OOP.Java2_ClassesAndObjects;

class car {
    String component1 = "Brake";
    String component2 = "Wheels";
    String component3 = "Steering Wheel";
}

public class CodeChallenge {
    public static void main(String[] args) {
        car carComponent1 = new car();
        car carComponent2 = new car();
        car carComponent3 = new car();
        System.out.println(carComponent1.component1);
        System.out.println(carComponent2.component2);
        System.out.println(carComponent3.component3);
    }
}

//the class is the group such as fruits, motor vehicles, sky and so on. and the objects are the mangoes and bananas for fruits, ford and volvo for motor vehicles and clouds and wind for the sky or anything related and inside of the group.