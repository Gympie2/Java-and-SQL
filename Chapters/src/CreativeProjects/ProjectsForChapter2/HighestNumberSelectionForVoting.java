package CreativeProjects.ProjectsForChapter2;

public class HighestNumberSelectionForVoting {
    public static void main(String[] args) {
        System.out.println("The age to vote must be over 25");

        String name1 = "Bane";
        String name2 = "Jane";

        int person1 = 32;
        int person2 = 14;

        System.out.println("\nHighest age is: " + Math.max(person1, person2));
        System.out.println("Youngest age is: " + Math.min(person1, person2));

        if (person1 >= 25) {
            System.out.println("\n" + name1 + ", you can vote!");
        } else if (person2 >= 24) {
            System.out.println("\n" + name2 + ", You can vote!");
        } else {
            System.out.println("\nYou cannot vote!");
        }
    }
}
