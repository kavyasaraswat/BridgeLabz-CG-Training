import java.util.*;

public class Commercial_waterbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usage = sc.nextInt();
        double usagecharge;
        double extra = 0;
        double discount = 0;

        if (usage <= 20) {
            usagecharge = usage * 15;
        } else if (usage <= 50) {
            usagecharge = 300 + (usage - 20) * 28;
        } else {
            usagecharge = 1140 + (usage - 50) * 42;
        }

        if (usage < 15) {
            discount = 100;
        }
        if (usage > 60) {
            extra = usagecharge * 12 / 100;
        }

        double totalbill = usagecharge + extra - discount;

        System.out.printf("Usage Charge: %.2f\n", usagecharge);
        System.out.printf("Extra: %.2f\n", extra);
        System.out.printf("Discount: %.2f\n", discount);
        System.out.printf("Total: %.2f\n", totalbill);
    }
}