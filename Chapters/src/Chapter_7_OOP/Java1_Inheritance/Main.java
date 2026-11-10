package Chapter_7_OOP.Java1_Inheritance;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.honk();
        myCar.brand = "BMW";
        System.out.println(myCar.brand);

        Train myTrain = new Train();
        myTrain.honk();
        myTrain.wagonAmount = 27;
        myTrain.brand = "Tomix";
        System.out.println(myTrain.wagonAmount);
        System.out.println(myTrain.brand);

        Vehicle myCarVehicle = new Car();
        myCarVehicle.honk();

        Motorcycle myMotorcycle = new Motorcycle();
    }
}