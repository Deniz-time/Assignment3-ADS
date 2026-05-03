import java.util.Arrays;

public class Task1 {
    public static void solve(int[] arr) {
        mergeSort(arr, 0, arr.length - 1, 0);
    }

    private static void mergeSort(int[] arr, int left, int right, int depth) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            System.out.println("  ".repeat(depth) + "Divide: " + Arrays.toString(Arrays.copyOfRange(arr, left, right + 1)));

            mergeSort(arr, left, mid, depth + 1);
            mergeSort(arr, mid + 1, right, depth + 1);

            merge(arr, left, mid, right);
            System.out.println("  ".repeat(depth) + "Merged: " + Arrays.toString(Arrays.copyOfRange(arr, left, right + 1)));
        }
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}