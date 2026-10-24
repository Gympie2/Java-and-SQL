package Chapter_6_OOP.Java4_Encapsulation;

public class CodeChallenge {

    static class personConfidential {
        private String firstName;
        private int Age;

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String newName) {
            this.firstName = newName;
        }
    }

    public static void main(String[] args) {

        personConfidential info = new personConfidential();
        info.setFirstName("John");
        System.out.println(info.getFirstName());
        System.out.println(info.firstName);
    }
}
