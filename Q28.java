import java.util.*;

public class Q28 {

    public static boolean IsDirectional(char ch) {
        return ch == 'N' || ch == 'E' || ch == 'W' || ch == 'S';
    }

    public static boolean Log(char[] arr) {
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            while (i < j && !IsDirectional(arr[i])) {
                i++;
            }

            while (i < j && !IsDirectional(arr[j])) {
                j--;
            }

            if (arr[i] != arr[j]) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        char[] arr = str.toCharArray();

        boolean result = Log(arr);
        System.out.println(result);

        sc.close();
    }
}
