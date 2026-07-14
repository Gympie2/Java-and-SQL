package Chapter_3.Java1_JavaSwitch;

public class CodeChallenge {
    public static void main(String[] args) {

        String username = "John";
        final int securityClearance = 2;

        switch (securityClearance) {
            case 1:
                System.out.println(username + ", you have been logged in as the owner");
                break;
            case 2:
                System.out.println(username + ", you have been logged in as the administrator");
                break;
            case 3:
                System.out.println(username + ", you have been logged in as priority");
                break;
            case 4:
                System.out.println(username + ", you have been logged in as a normal user");
                break;
            default:
                System.out.println("Error. Such a security clearance does not exist");
        }
    }
}
