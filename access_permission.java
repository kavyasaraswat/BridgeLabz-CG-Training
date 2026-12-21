import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        String view = "No";
        String edit = "No";
        String delete = "No";

        if (code >= 4) {
            delete = "Yes";
            code = code - 4;
        }
        if (code >= 2) {
            edit = "Yes";
            code = code - 2;
        }
        if (code >= 1) {
            view = "Yes";
        }

        System.out.println("View: " + view);
        System.out.println("Edit: " + edit);
        System.out.println("Delete: " + delete);
    }
}