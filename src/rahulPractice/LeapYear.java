package rahulPractice;
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(+year+ "is a leap year");
        }
        else {
            System.out.println(+year + " is not a leap year");
        }
    }
}

/*public class LeapYear {
    public static void main(String[] args) {
        int year = 2025; // Replace with the year you want to check
        boolean isLeapYear = false;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            isLeapYear = true;
        }

        if (isLeapYear) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}*/
