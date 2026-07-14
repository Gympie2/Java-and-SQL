package Chapter_5_OOP.Java3_ClassAttributes;

class userInfo {
    final String firstName = "Abigail";
    final String lastName = "Mael";
    int age = 22;
}

    public class CodeChallengeTOIMPROVE {
        public static void main(String[] args) {
            userInfo userValues = new userInfo();
            System.out.println("Name: " + userValues.firstName + " " + userValues.lastName);
            System.out.println("Age: " + userValues.age);
        }
}



//will learn more about getters and encapsulation for security measures