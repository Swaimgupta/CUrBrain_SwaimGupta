import java.util.Arrays;

public class Q30 {
    public static int[] sortedSquares(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        int k = arr.length - 1;
        int[] result = new int[arr.length];

        while (k >= 0) {
            int left = arr[i] * arr[i];
            int right = arr[j] * arr[j];

            if (left > right) {
                result[k] = left;
                i++;
            } else {
                result[k] = right;
                j--;
            }
            k--;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {-7, -3, 2, 3, 11};
        int[] result = sortedSquares(arr);
        System.out.println(Arrays.toString(result));
    }
}
