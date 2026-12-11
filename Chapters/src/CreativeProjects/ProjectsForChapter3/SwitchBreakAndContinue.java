package CreativeProjects.ProjectsForChapter3;

public class SwitchBreakAndContinue {
    public static void main(String[] args) {

        String planStrategy = "Plan to be skipped: ";
        int chosenStrategy = 3;

        for (chosenStrategy = 1; chosenStrategy <= 4; chosenStrategy++) {

            switch (chosenStrategy) {
                case 1:
                    break;

                case 2:
                    break;

                case 3:
                    System.out.println(planStrategy + "C");
                    continue;

                case 4:
                    break;

                default:
                    System.out.println("No Plan Chosen");
            }
        }
    }
}

//really basic. What I want to improve next or in the future is:
//Implement an if so that the loop goes through every variable and then proceeds to print out a message for the skipped one
//Make the code easier to read and understand with a clear intention of what the goal was (It's kind of random right now)
//Make it so that every variable has a use (You can see that case 1, 2, 4 and default have no use due to fixed values and not being called upon,
//giving them no actual real use.

