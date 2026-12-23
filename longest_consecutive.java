import java.util.*;

public class longest_consecutive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int current = 1;
        int best = 1;

        for (int i = 1; i < n; i++) {
            if (a[i] == a[i - 1]) {
                continue;
            } else if (a[i] == a[i - 1] + 1) {
                current++;
            } else {
                current = 1;
            }

            if (current > best) {
                best = current;
            }
        }

        System.out.println("Longest Length: " + best);
    }
}