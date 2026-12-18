import java.util.Scanner;

public class Q29 {

    public static boolean chronological(String target, String events) {
        int i = 0; // Scans events
        int j = 0; // Scans target

        while (i < events.length() && j < target.length()) {
            if (target.charAt(j) == events.charAt(i)) {
                j++;
            }
            i++;
        }

        return j == target.length();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter target: ");
        String target = sc.nextLine();

        System.out.print("Enter events: ");
        String events = sc.nextLine();

        System.out.println(chronological(target, events));

        sc.close();
    }
}
