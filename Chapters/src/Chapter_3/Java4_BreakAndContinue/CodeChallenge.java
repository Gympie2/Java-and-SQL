package Chapter_3.Java4_BreakAndContinue;

public class CodeChallenge {
    public static void main(String[] args) {

        int row = 132;
        while (true) {
            System.out.println(row);

            if (row == 13) {
                break;
            }
            row--;
        }
    }
}

//using int row = 132, the value STARTS at 132. If you use row++ then it will go on to infinity as it doesn't break. It never finds 13 to break in the first place because it starts from 132
//So it can be inversed with row--, so it starts from 132 and goes down until it finds 13 and stops

//break = stop the loop completely.
//continue = skip this round, but keep looping.
