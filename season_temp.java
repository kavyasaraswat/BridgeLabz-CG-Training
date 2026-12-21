import java.util.Scanner;

public class season_temp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String season = sc.next();
        int temperature = sc.nextInt();
        String mode;

        if (season.equalsIgnoreCase("S")) {
            if (temperature > 28) {
                mode = "High Cool";
            } else if (temperature >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else {
            if (temperature < 16) {
                mode = "High Heat";
            } else if (temperature <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        }

        System.out.println("Mode: " + mode);
    }
}