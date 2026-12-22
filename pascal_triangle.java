import java.util.*;

public class pascal_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalrows = sc.nextInt();
        int[] values = new int[totalrows];

        for (int i = 0; i < totalrows; i++) {
            values[i] = 1;
            for (int j = i - 1; j >= 1; j--) {
                values[j] = values[j] + values[j - 1];
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(values[j] + " ");
            }
            System.out.println();
        }
    }
}