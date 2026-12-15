package Chapter_8_OOP.Java4_Enums;

public class EnumsButWithDates {
    public static void main(String[] args) {

        Person chosenPerson = Person.MARY;

        switch (chosenPerson) {
            case JOHN:
                System.out.println("\nJohn's Birthday is on 4/03/1998");
                break;

            case MARY:
                System.out.println("\nMary's Birthday is on 13/04/1978");
                break;

            case BOB:
                System.out.println("\nBob's Birthday is on 24/09/2001");
        }

    }
}

//it's an average code,
//obviously missing usability since the values are static and case mary will always be chosen unless the object chosenPerson calls a different enum value
//over-all not bad, but i would like to figure out how to make it interactive (as in having the person type in one of the three names,
//and then their birthdays get fetched in the output)

//it requires scanner and exception which i don't have mastery over yet
//more over, enums can also hold values themselves meaning i no longer need to add switch cases to type out the birthdays. Will try once I reach exceptions