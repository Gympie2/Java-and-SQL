package CreativeProjects.ProjectsForChapter1;


public class Personal_Profile {
    public static void main(String[] args) {

        String firstName = "Frank";
        String lastName = "Sinatra";
        String birthMonth = "May";
        String location = "United Kingdom, Plymouth University arts student campus";
        int age = 32;

        if (age >= 18) {
            System.out.println("Age verified to be over 18");
            System.out.println("Info can be printed out");

            System.out.println("\nFull Name: " + firstName + " " + lastName);
            System.out.println("Age: " + age);
            System.out.println("Birth Month: " + birthMonth);
            System.out.println("Location: " + location);
            System.out.println("Age next year: " + (age + 1));
            System.out.println("Age in a decade: " + (age + 10));
            System.out.println("Age in a month: " + age);
        } else {
            System.out.println("Age verified to be under 18. Confidential info cannot be printed out");

            System.out.println("\nFirst Name: " + firstName);
            System.out.println("Birth Month: " + birthMonth);
            System.out.println("Age: " + age);
            System.out.println("Age next year: " + (age + 1));
            System.out.println("Age in a decade: " + (age + 10));
            System.out.println("Age in a month: " + age);
        }

    }

}
