package Chapter_7_OOP.Java3_superKeyword;

public class superKeywordExample {
    public static void main(String[] args) {
        connectedBitsUsage callObject = new connectedBitsUsage();
        connectedBits callObject2 = new connectedBits();
        callObject.thisIsMethodOne();
        callObject2.thisIsMethodOne();
    }
}

//The code is alright at best. I also wanted to add a string to MethodOne, but that ended up making things a bit confusing (at least for me)
//and I thought it is best to keep it simple