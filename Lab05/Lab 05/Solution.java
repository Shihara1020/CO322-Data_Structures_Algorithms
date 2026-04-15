import java.util.*;

public class Solution {

    public static int[] combine(int[] list1, int[] list2) {
        int totalLength = list1.length + list2.length;
        int[] temp = new int[totalLength];

        int i = 0, j = 0, k = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i] <= list2[j]) {
                temp[k++] = list1[i++];
            } else {
                temp[k++] = list2[j++];
            }
        }

        while (i < list1.length) {
            temp[k++] = list1[i++];
        }

        while (j < list2.length) {
            temp[k++] = list2[j++];
        }

        return temp;
    }

    public static int[] mergeSort(int[] listA) {
        if (listA.length <= 1) {
            return listA;
        }

        int mid = listA.length / 2;

        int[] left = Arrays.copyOfRange(listA, 0, mid);
        int[] right = Arrays.copyOfRange(listA, mid, listA.length);

        left = mergeSort(left);
        right = mergeSort(right);

        return combine(left, right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();  
        sc.nextLine();        

        for (int i = 0; i < t; i++) {
            String[] input = sc.nextLine().split(" ");
            int[] arr = new int[input.length];

            for (int j = 0; j < input.length; j++) {
                arr[j] = Integer.parseInt(input[j]);
            }

            int[] sorted = mergeSort(arr);

            for (int num : sorted) {
                System.out.print(num + " ");
            }
            
            System.out.println();
                    
        }

        sc.close();
    }
}
