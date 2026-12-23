import java.util.*;

public class stock_profit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int minprice = a[0];
        int bestprofit = 0;
        int buyprice = a[0];
        int sellprice = a[0];

        for (int i = 1; i < n; i++) {
            int profit = a[i] - minprice;

            if (profit > bestprofit) {
                bestprofit = profit;
                buyprice = minprice;
                sellprice = a[i];
            }

            if (a[i] < minprice) {
                minprice = a[i];
            }
        }

        System.out.println( bestprofit);
        System.out.println( buyprice);
        System.out.println( sellprice);
    }
}