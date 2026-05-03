import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] dataset = {55, 30, 16, 44, 13, 65, 77, 59, 91, 82};
        int target2 = 16;

        System.out.println("--- Task 1: Merge Sort ---");
        Task1.solve(dataset.clone());

        System.out.println("\n--- Task 2: Quick Sort ---");
        Task2.solve(dataset.clone());

        System.out.println("\n--- Task 3: Heap Sort ---");
        Task3.solve(dataset.clone());

        System.out.println("\n--- Task 4: D&C (Min-Max) ---");
        Task4.solve(dataset.clone());

        System.out.println("\n--- Task 5: Hashing (M=7) ---");
        Task5.solve(dataset.clone());

        System.out.println("\n--- Task 6: Binary Search ---");
        Task6.solve(dataset.clone(), target2);
    }
}