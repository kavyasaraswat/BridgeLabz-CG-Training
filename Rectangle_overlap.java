import java.util.*;

public class Rectangle_overlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int firstleft = sc.nextInt();
        int firstbottom = sc.nextInt();
        int firstright = sc.nextInt();
        int firsttop = sc.nextInt();

        int secondleft = sc.nextInt();
        int secondbottom = sc.nextInt();
        int secondright = sc.nextInt();
        int secondtop = sc.nextInt();

        int width = Math.min(firstright, secondright) - Math.max(firstleft, secondleft);
        int height = Math.min(firsttop, secondtop) - Math.max(firstbottom, secondbottom);

        if (width > 0 && height > 0) {
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + width * height);
        } else {
            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0");
        }
    }
}