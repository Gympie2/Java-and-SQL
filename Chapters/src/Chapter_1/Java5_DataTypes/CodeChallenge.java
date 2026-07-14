package Chapter_1.Java5_DataTypes;

public class CodeChallenge {
    public static void main(String[] args) {

        int studentID = 5446;
        double score = 5.8;
        char grade = 'A';
        var initials = 'V'; //var recognizes that the following text after it matches a char primitive, so it makes it a char
        byte shortNum = 55;
        long bigNum = 100000000;

        System.out.println(studentID);
        System.out.println(score);
        System.out.println(grade);
        System.out.println(initials);
        System.out.println(shortNum);
        System.out.println(bigNum);

        }
    }
