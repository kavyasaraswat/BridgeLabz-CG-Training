import java.util.*;

public class grid_90degree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                grid[row][column] = sc.nextInt();
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int column = row + 1; column < 3; column++) {
                int temp = grid[row][column];
                grid[row][column] = grid[column][row];
                grid[column][row] = temp;
            }
        }

        for (int row = 0; row < 3; row++) {
            int temp = grid[row][0];
            grid[row][0] = grid[row][2];
            grid[row][2] = temp;
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int row = 0; row < 3; row++) {
            System.out.println("[" + grid[row][0] + ", " + grid[row][1] + ", " + grid[row][2] + "]");
        }
    }
}