import java.util.Scanner;

public class Solution {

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
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  
        sc.nextLine();         
        for (int t = 0; t < n; t++) {
            String[] input = sc.nextLine().split(" ");
            int[] arr = new int[input.length];

            for (int i = 0; i < input.length; i++) {
                arr[i] = Integer.parseInt(input[i]);
            }

            quickSort(0, arr.length - 1, arr);

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i != arr.length - 1) System.out.print(" ");
            }
            System.out.println();
        }

        sc.close();
    }
}