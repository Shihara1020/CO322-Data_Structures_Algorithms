import java.util.Random;

public class Solution4 {

    public static int partition(int Low, int High, int[] arr) {
        int pivot = arr[Low];
        int i = Low + 1;

        for (int j = Low + 1; j <= High; j++) {
            if (arr[j] < pivot) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }

        int temp = arr[Low];
        arr[Low] = arr[i - 1];
        arr[i - 1] = temp;

        return i - 1;
    }

    public static void quickSort(int L, int M, int[] arr) {
        if (L < M) {
            int j = partition(L, M, arr);
            quickSort(L, j - 1, arr);
            quickSort(j + 1, M, arr);
        }
    }

    public static void main(String[] args) {
        // ===== JIT Warmup Phase =====
        // Run quickSort many times on throwaway data so the JIT compiler
        // finishes compiling to native code before measurements begin.
        Random warmupRand = new Random(0);
        for (int w = 0; w < 500; w++) {
            int[] warmupArr = new int[1000];
            for (int i = 0; i < warmupArr.length; i++) warmupArr[i] = warmupRand.nextInt(10000) + 1;
            quickSort(0, warmupArr.length - 1, warmupArr);
        }

        // Input sizes to test
        int[] inputSizes = {100, 200, 300, 400, 500, 600, 700, 800, 900, 1000};

        for (int n : inputSizes) {
            // ===== Scenario A: Sorted Input =====
            int[] sortedArr = new int[n];
            for (int i = 0; i < n; i++) sortedArr[i] = i + 1;

            long start = System.nanoTime();
            quickSort(0, n - 1, sortedArr);
            long end = System.nanoTime();
            System.out.println("Sorted input, n=" + n + ", time=" + (end - start)/1e6 + " ms");

            // ===== Scenario B: Random Input =====
            int trials = 10;
            double totalTime = 0;
            for (int t = 0; t < trials; t++) {
                int[] randomArr = new int[n];
                Random rand = new Random(t); // fixed seed per trial
                for (int i = 0; i < n; i++) randomArr[i] = rand.nextInt(1000) + 1;

                long startRnd = System.nanoTime();
                quickSort(0, n - 1, randomArr);
                long endRnd = System.nanoTime();
                totalTime += (endRnd - startRnd)/1e6;
            }
            System.out.println("Random input, n=" + n + ", avg time=" + (totalTime/trials) + " ms");
        }
    }
}