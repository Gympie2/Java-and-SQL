package Chapter_6_OOP.Java1_Constructors;

public class CodeChallenge {

    static class carModels {
        String modelName;
        int modelYear;

        //this is the constructor
        public carModels(String name, int year) {
            modelName = name;
            modelYear = year;
        }
    }
        //and it ends here


    public static void main(String[] args) {

        carModels car1 = new carModels("BMW", 2003);
        carModels car2 = new carModels("Mercedes", 2009);
        carModels car3 = new carModels("Lexus", 2015);

        System.out.println("Here are three cars and their model years: ");
        System.out.println(car1.modelName + ", " + car1.modelYear);
        System.out.println(car2.modelName + ", " + car2.modelYear);
        System.out.println(car3.modelName + ", " + car3.modelYear);
    }
}
