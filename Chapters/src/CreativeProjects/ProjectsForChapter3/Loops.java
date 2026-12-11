package CreativeProjects.ProjectsForChapter3;

public class Loops {
    public static void main(String[] args) {

        System.out.println("Check clearance 1-5.");
        String userName = "John";
        int userClearance = 3;
        int adminClearance = 5;

//        if (userClearance >= adminClearance) {
//            System.out.println("Access granted\n");
//        } else {
//            System.out.println("Access denied to higher commands\n");
//        }

        //ternary operator:
        String values = (userClearance >= adminClearance)
                ? "Access granted\n"
                : "Access denied to higher commands\n";
                System.out.println(values);

        while (userClearance >= adminClearance) {
            System.out.println("Access granted");
            break;
        }

        System.out.println("Following check: ");

        for (int i = 0; i <= adminClearance; i++) {
            System.out.println("Clearance check 1-5: " + i);

            if (i == userClearance) {
                System.out.println("Clearance found: " + userClearance);
                break;
            }
        }
    }
}

//simple code using three loops: if, while and for
//What I wish to improve in the future is to instead add a possible input method so that the values aren't static and instead are interactive,
//Making the code more compact: tightening it up and switching any variables that might take space with others that take less
//Overall it was good practice, I've put every variable to use this time, so I'll see how I might be able to make it more compact rather than
//so spread out