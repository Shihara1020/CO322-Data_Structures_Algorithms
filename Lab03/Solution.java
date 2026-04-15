import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    static class Item implements Comparable<Item> {
        int value;
        int originalIndex;

        Item(int value, int originalIndex) {
            this.value = value;
            this.originalIndex = originalIndex;
        }

        @Override
        public int compareTo(Item other) {
            return Integer.compare(this.value, other.value);
        }
    }

    public static int binarySearch(Item[] arr,int target) {
        int start = 0, end = arr.length - 1;
        int result = -1;

        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid].value == target) {
                result = arr[mid].originalIndex;
                end = mid - 1; 
            } else if (arr[mid].value > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

    return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int S = sc.nextInt();

        int N = sc.nextInt();

        Item[] items = new Item[N];
        for (int i = 0; i < N; i++) {
            int value = sc.nextInt();
            items[i] = new Item(value, i); 
        }

        Arrays.sort(items);

        int originalIndex = binarySearch(items,S);

        if (originalIndex == -1) {
            System.out.println("Bicon Horn is not found");
        } else {
            System.out.println("Bicon Horn is present at index " + originalIndex);
        }

        sc.close();
    }
}
