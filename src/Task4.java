public class Task4 {
    public static void solve(int[] arr) {
        MinMax res = getMinMax(arr, 0, arr.length - 1);
        System.out.println("Min: " + res.min + ", Max: " + res.max);
        System.out.println("Range (Max-Min): " + (res.max - res.min));
    }

    static class MinMax { int min, max; }

    private static MinMax getMinMax(int[] arr, int low, int high) {
        MinMax res = new MinMax();
        if (low == high) {
            res.min = res.max = arr[low];
            return res;
        }
        if (high == low + 1) {
            res.min = Math.min(arr[low], arr[high]);
            res.max = Math.max(arr[low], arr[high]);
            return res;
        }
        int mid = (low + high) / 2;
        MinMax l = getMinMax(arr, low, mid);
        MinMax r = getMinMax(arr, mid + 1, high);
        res.min = Math.min(l.min, r.min);
        res.max = Math.max(l.max, r.max);
        return res;
    }
}
