package Chapter_2.Java5_IfElse;

public class CodeChallenge_Improvement1 {
    public static void main(String[] args) {

        String username = "John";

        final int owner = 1;
        final int administrator = 2;
        final int priority = 3;
        final int normalUser = 4;

        int securityClearance = 2;

        String role;

        if (securityClearance == 1) {
            role = "owner";
        }
        else if (securityClearance == 2) {
            role = "administrator";
        }
        else if (securityClearance == 3) {
            role = "priority";
        }
        else {
            role = "normal user";
        }
        if (securityClearance < 1 || securityClearance > 4) {
            System.out.println("Invalid security clearance");
            return;
        }
        System.out.println(username + ", you have been logged in as the " + role);
    }
}
