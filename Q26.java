import java.util.*;

public class Q26 {

    public static void segregateEven(int[] arr) {
        int i = 0;
        int j = i + 1;

        while (j < arr.length) {
            if (arr[j] % 2 == 0 && arr[i] % 2 != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j++;
            } else if (arr[j] % 2 == 0 && arr[i] % 2 == 0) {
                j++;
                i++;
            } else {
                j++;
            }
        }

        int t = 0;
        while (t < arr.length) {
            System.out.println(arr[t]);
            t++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        segregateEven(arr);
    }
}
