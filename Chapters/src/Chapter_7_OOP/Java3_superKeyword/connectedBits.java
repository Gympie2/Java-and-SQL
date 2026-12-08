package Chapter_7_OOP.Java3_superKeyword;

public class connectedBits {
    public void thisIsMethodOne() {
        System.out.println("this is method one");
    }
}

class connectedBitsUsage extends connectedBits {
    public void thisIsMethodOne() {
        super.thisIsMethodOne();
        System.out.println("this is also method one but different");
    }
}