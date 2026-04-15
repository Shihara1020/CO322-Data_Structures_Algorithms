class MinHeap {

    private int[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    // Check if heap is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check if heap is full
    public boolean isFull() {
        return size == capacity;
    }

    // Get minimum element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Heap is empty");
            return -1;
        }
        return heap[0];
    }

    // Insert element
    public void insert(int x) {

        if (isFull()) {
            System.out.println("Heap is full");
            return;
        }

        heap[size] = x;
        int i = size;
        size++;

        // Heapify-up
        while (i != 0 && heap[parent(i)] > heap[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Remove minimum element
    public int removeMin() {

        if (isEmpty()) {
            System.out.println("Heap is empty");
            return -1;
        }

        int root = heap[0];

        heap[0] = heap[size - 1];
        size--;

        heapifyDown(0);

        return root;
    }

    // Heapify-down
    private void heapifyDown(int i) {

        int smallest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] < heap[smallest])
            smallest = left;

        if (right < size && heap[right] < heap[smallest])
            smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    // Parent index
    private int parent(int i) {
        return (i - 1) / 2;
    }

    // Left child
    private int leftChild(int i) {
        return 2 * i + 1;
    }

    // Right child
    private int rightChild(int i) {
        return 2 * i + 2;
    }

    // Swap function
    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // Print heap
    public void printHeap() {
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }
}

public class Solution {
    public static void main(String[] args) {

        MinHeap heap = new MinHeap(10);

        heap.insert(20);
        heap.insert(10);
        heap.insert(30);
        heap.insert(5);
        heap.insert(40);

        System.out.println("Heap after insertions:");
        heap.printHeap();

        System.out.println("Minimum element: " + heap.peek());

        System.out.println("Removed Min: " + heap.removeMin());
        System.out.println("Heap after removing min:");
        heap.printHeap();

        System.out.println("Removed Min: " + heap.removeMin());
        System.out.println("Heap after removing min:");
        heap.printHeap();
    }
}