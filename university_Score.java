import java.util.*;

public class university_Score {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int firstmark = sc.nextInt();
        int secondmark = sc.nextInt();
        int thirdmark = sc.nextInt();

        double percentage = (firstmark + secondmark + thirdmark) / 3.0;
        double score = percentage / 10;
        String standing;

        if (firstmark < 40 || secondmark < 40 || thirdmark < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && firstmark >= 50 && secondmark >= 50 && thirdmark >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        System.out.printf("Percentage: %.2f\n", percentage);
        System.out.printf("Score: %.2f\n", score);
        System.out.println("Standing: " + standing);
    }
}