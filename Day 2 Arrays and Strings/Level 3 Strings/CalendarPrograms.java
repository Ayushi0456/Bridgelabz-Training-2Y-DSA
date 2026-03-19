import java.util.Scanner;

public class CalendarPrograms {

    // Method to check leap year
    public static boolean isLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    public static int getDays(int month, int year) {
        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};

        if (month == 2 && isLeap(year)) {
            return 29;
        }
        return days[month - 1];
    }

    // Method to get month name
    public static String getMonthName(int month) {
        String[] months = {"January","February","March","April","May","June",
                           "July","August","September","October","November","December"};

        return months[month - 1];
    }

    // Method to find first day using Gregorian formula
    public static int getFirstDay(int month, int year) {
        int d = 1; // first date

        int y0 = year - (14 - month) / 12;
        int x = y0 + y0/4 - y0/100 + y0/400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;

        int d0 = (d + x + (31 * m0) / 12) % 7;

        return d0; // 0 = Sunday, 1 = Monday ...
    }

    // Display calendar
    public static void displayCalendar(int month, int year) {

        int firstDay = getFirstDay(month, year);
        int totalDays = getDays(month, year);

        System.out.println("\n  " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // spacing
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        // printing days
        for (int day = 1; day <= totalDays; day++) {
            System.out.printf("%3d ", day);

            if ((day + firstDay) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        displayCalendar(month, year);
        sc.close();
    }
}
