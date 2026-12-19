import java.util.*;
public class loan_approval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int credit = sc.nextInt();
        int annualincome = sc.nextInt();
        int debt = sc.nextInt();

        String decision;

        if (credit < 600) {
            decision = "Rejected";
        } else if (credit >= 750 && debt <= 40) {
            decision = "Approved prime 9%";
        } else if (credit <= 749 && debt <= 35 && annualincome >= 400000) {
            decision = "Approved standard 11.5%";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Decision: " + decision);
    }
}