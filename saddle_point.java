import java.util.*;
public class saddle_point{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int[][] grid = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                grid[row][column] = sc.nextInt();
            }
        }

        boolean found = false;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                boolean issaddle = true;

                for (int check = 0; check < 3; check++) {
                    if (grid[row][check] < grid[row][column]) {
                        issaddle = false;
                    }
                    if (grid[check][column] > grid[row][column]) {
                        issaddle = false;
                    }
                }

                if (issaddle) {
                    System.out.println("Saddle Point: " + grid[row][column]);
                    System.out.println("Row: " + (row + 1));
                    System.out.println("Column: " + (column + 1));
                    found = true;
                }
            }
        }

        if (found == false) {
            System.out.println("No Saddle Point");
        }
    }
}