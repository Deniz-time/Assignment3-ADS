import java.util.Arrays;

public class Task6 {
    public static void solve(int[] arr, int target) {
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            System.out.println("L:" + low + " H:" + high + " M:" + mid + " V:" + arr[mid]);
            if (arr[mid] == target) return;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
    }
}