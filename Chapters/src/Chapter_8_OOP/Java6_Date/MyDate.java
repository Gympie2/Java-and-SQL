package Chapter_8_OOP.Java6_Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MyDate {
    public static void main(String[] args) {
        LocalDate currentDayDate = LocalDate.now();
        System.out.println("\nCurrent day date: " + currentDayDate);

        LocalTime currentTime = LocalTime.now();
        System.out.println("Current time with nanoseconds: " + currentTime);

        LocalDateTime bothDateAndTime = LocalDateTime.now();
        System.out.println("\nBoth date and time before formatting: " + bothDateAndTime);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm:ss");

        String formattedDate = bothDateAndTime.format(formatter);
        System.out.println("\nFormatted date: " + formattedDate);
    }
}


/*
LocalDate Represents a date (year, month, day (yyyy-MM-dd))
LocalTime Represents a time (hour, minute, second and nanoseconds (HH-mm-ss-ns))
LocalDateTime Represents both a date and a time (yyyy-MM-dd-HH-mm-ss-ns)
DateTimeFormatter Formatter for displaying and parsing date-time objects

The ofPattern() method accepts all sorts of values, if you want to display the date and time differently, you can
 */