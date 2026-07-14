package Chapter_2.Java5_IfElse;

public class CodeChallenge {
    public static void main(String[] args) {

        String username = "John";

        boolean isLoggedIn = true;

        int securityLevelClearance = 2;

        if (!isLoggedIn) {
            System.out.println("You need to login");
        }
        else if (securityLevelClearance == 1) {
            System.out.println(username + ", you have bee logged in as the owner");
        }
        else if (securityLevelClearance == 2) {
            System.out.println(username + ", you have been logged in as an administrator");
        }
        else if (securityLevelClearance == 3) {
            System.out.println(username + ", you have been logged in as priority");
        }
        else if (securityLevelClearance == 4) {
            System.out.println(username + ", you have been logged in as a normal user");
        }
        else {
            System.out.println("Unknown clearance level");
        }
    }
}


//&& (AND) - all conditions must be true
//|| (OR) - at least one condition must be true
//! (NOT) - reverses a condition (true = false, false = true)