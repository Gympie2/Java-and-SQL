package CreativeProjects.ProjectsForChapter2;

public class AgeChecker {
    public static void main(String[] args) {

        String andrewName = "Andrew";
        String celeneName = "Celene";

        int andrewAge = 19;
        int celeneAge = 22;

        boolean areOverEighteen = false;

        if (areOverEighteen) {
            System.out.println(andrewName + " and " + celeneName + "are over 18");
        } else if (!areOverEighteen) {
            System.out.println(andrewName + " and " + celeneName + " are NOT over 18");
        } else {
            System.out.println("This shouldn't exist");
        }
    }
}
