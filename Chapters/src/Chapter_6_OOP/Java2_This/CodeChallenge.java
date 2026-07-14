package Chapter_6_OOP.Java2_This;

public class CodeChallenge {

    int modelYear;
    String modelName;

    public CodeChallenge(String modelName) {
        this(2020, "Mustang");
    }

    public CodeChallenge(int modelYear, String modelName) {
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }

    public static void main(String[] args) {

        CodeChallenge car1 = new CodeChallenge("Mustang");
        CodeChallenge car2 = new CodeChallenge(1964, "Corvette");


        car1.printInfo();
        car2.printInfo();
    }
}
