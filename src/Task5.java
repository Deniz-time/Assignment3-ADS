import java.util.Arrays;

public class Task5 {
    public static void solve(int[] arr) {
        int M = 7;
        Integer[] table = new Integer[M];
        int count = 0;

        for (int key : arr) {
            if (count >= M) {
                System.out.println("Table is full! Cannot insert: " + key);
                continue;
            }

            int h = Math.floorMod(key, M);
            int pos = h;
            int i = 0;

            while (table[pos] != null) {
                i++;
                pos = (h + i) % M;

                if (i >= M) break;
            }

            if (table[pos] == null) {
                table[pos] = key;
                count++;
            }
        }
        System.out.println("Hash Table (M=7): " + Arrays.toString(table));
    }
}