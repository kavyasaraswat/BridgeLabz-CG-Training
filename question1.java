
import java.util.*;

public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();

        int baseTax;

        if (income <= 300000) {
            baseTax = 0;
        } else if (income <= 700000) {
            baseTax = (income - 300000) * 5 / 100;
        } else if (income <= 1200000) {
            baseTax = 20000 + (income - 700000) * 10 / 100;
        } else {
            baseTax = 70000 + (income - 1200000) * 15 / 100;
        }

        int cess = baseTax * 4 / 100;
        int totalTax = baseTax + cess;
        int netTakeHome = income - totalTax;

        System.out.println("Base Tax: " + baseTax);
        System.out.println("Cess: " + cess);
        System.out.println("Total Tax: " + totalTax);
        System.out.println("Net Take-Home: " + netTakeHome);

        sc.close();
    }
}