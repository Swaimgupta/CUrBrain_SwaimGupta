import java.util.*;

public class Q27 {

    public static boolean boolSum(int[] arr, int value) {

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {

            int sum = arr[i] + arr[j];

            if (sum > value) {
                j--;
            } else if (sum < value) {
                i++;
            } else {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value:");
        int target = sc.nextInt();

        int[] arr = {1, 3, 5, 7};

        boolean result = boolSum(arr, target);

        System.out.println(result);

        sc.close();
    }
}
