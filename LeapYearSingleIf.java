import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int year;

        System.out.print("Enter a year: ");
        year = sc.nextInt();

        if (year >= 1582 && (year % 4 == 0 && year % 100 != 0 || year % 400 == 0)) {
            System.out.println("Year is a Leap Year");
        } else if (year < 1582) {
            System.out.println("Please enter a year >= 1582");
        } else {
            System.out.println("Year is not a Leap Year");
        }

        sc.close();
    }
}