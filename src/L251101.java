import java.util.Scanner;

public class L251101 {

    private static final int CURRENT_YEAR = 2025;
    private static final int CURRENT_MONTH = 11;
    private static final int CURRENT_DAY = 1;
    private static final int LEGAL_AGE = 18;

    public static void main(String[] args) {
        System.out.println("pls enter you birth date");
        Scanner scanner = new Scanner(System.in);
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();

        if (isAllowed(day, month, year)){//LEGAL_AGE < 3.5.2007 --> 2.5.2025
            System.out.println("have a blass");
        }else{

            System.out.println("maybe next yeat ;)");
        }
    }

    //Exists (Any) | All
    private static boolean isAllowed(int day, int month, int year) {
return LEGAL_AGE < CURRENT_YEAR - year     ||    (LEGAL_AGE == CURRENT_YEAR - year && month < CURRENT_MONTH) ||
        (LEGAL_AGE == CURRENT_YEAR - year && month == CURRENT_MONTH && day < CURRENT_DAY);
    }

}
