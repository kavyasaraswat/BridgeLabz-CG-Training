import java.util.*;

public class hotel_bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char roomtype = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peakseason = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        int baserate = 0;
        if (roomtype == 'S') baserate = 2500;
        if (roomtype == 'D') baserate = 4000;
        if (roomtype == 'U') baserate = 7000;

        int nightlyrate = baserate;

        if (peakseason.equalsIgnoreCase("Yes")) {
            nightlyrate = baserate * 125 / 100;
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyrate = nightlyrate + 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyrate = nightlyrate + 350;
        }

        int totalbill = nightlyrate * nights;

        System.out.println("Nightly Rate: " + nightlyrate);
        System.out.println("Total Bill: " + totalbill);
    }
}