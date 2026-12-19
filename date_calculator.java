import java.util.*;

public class date_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] parts = sc.next().split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int[] monthdays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            monthdays[1] = 29;
        }
        day++;
        if (day > monthdays[month - 1]) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d", day, month, year);
    }
}