import java.util.Scanner;

public class quadratic_roots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        System.out.printf("Discriminant: %.2f%n", d);

        if (d > 0) {
            double rootone = (-b + Math.sqrt(d)) / (2 * a);
            double roottwo = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f%n", rootone);
            System.out.printf("Root 2: %.2f%n", roottwo);
        } else if (d == 0) {
            double root = -b / (2 * a);
            System.out.println("Nature: One Repeated Root");
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.println("Nature: Complex (No Real Roots)");
        }
    }
}