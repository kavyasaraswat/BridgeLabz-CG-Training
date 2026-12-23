import java.util.*;

public class kadance_algo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();
        int current = sc.nextInt();
        int beststreak = current;

        for (int day = 1; day < total; day++) {
            int todayprofit = sc.nextInt();

            if (current + todayprofit > todayprofit) {
                current = current + todayprofit;
            } else {
                current = todayprofit;
            }

            if (current > beststreak) {
                beststreak = current;
            }
        }

        System.out.println("bestStreak"+beststreak);
    }
}