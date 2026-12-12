package Chapter_8_OOP.Java1_Interface;

interface Mercedes {
    public void mercedesbenz();
    public void mercedesClass();
}

interface HondaMotors {
    public void honda();
    public void hondaSeries();
}

class Cars implements Mercedes, HondaMotors  {

    public void mercedesbenz() {
        System.out.println("\nMercedes Benz");
    }
    public void mercedesClass() {
        System.out.println("Mercedes E Class");
    }

    public void honda() {
        System.out.println("\nHonda Motors");
    }
    public void hondaSeries() {
        System.out.println("Honda Civic");
    }
}

public class InterfacesWithCars {
    public static void main(String[] args) {

        Cars carsBrandNameAndType = new Cars();
        carsBrandNameAndType.mercedesbenz();
        carsBrandNameAndType.mercedesClass();
        carsBrandNameAndType.honda();
        carsBrandNameAndType.hondaSeries();
    }
}

//With interfaces, inheritance is now extended,
//otherwise not possible because java only lets a class inherit once from a super class,
//but by implementing multiple interfaces as you've seen above, that becomes possible