package Chapter_7_OOP.Java2_Polymorphism;

public class ClassAndObjectReuse {
    public static void main(String[] args) {

        MyInteger myInteger = new MyInteger();
        MySecondInteger mySecondInteger = new MySecondInteger();
        MyThirdInteger myThirdInteger = new MyThirdInteger();
        myInteger.printInteger();
        mySecondInteger.printSecondInteger();
        myThirdInteger.printThirdInteger();
    }
}
