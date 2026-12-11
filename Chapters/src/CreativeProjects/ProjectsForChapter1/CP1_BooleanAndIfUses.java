package CreativeProjects.ProjectsForChapter1;

public class CP1_BooleanAndIfUses {
        public static void main(String[] args) {

            String andrewName = "Andrew";
            String celeneName = "Celene";

            int andrewAge = 18;
            int celeneAge = 12;


            if (andrewAge >= 18 && celeneAge >= 18) {
                System.out.println(andrewName + " and " + celeneName + " are over 18");
            } else if (andrewAge >= 18 || celeneAge >= 18) {
                System.out.println("Only one is over 18");
            } else {
                System.out.println("Neither is at least 18");
            }
        }
    }

