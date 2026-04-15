/**
 * Simple sorting algorithms and their performance
 *
 * Reg  : E/21/087
 * Name : Dewagedara D.M.E.S.E.
 *
 */

public class Sort {

    //create an array of given size and populate it with random data  
    static int [] create_rand_data(int size_of_array) {
	int [] data = new int[size_of_array];
	int i; 
	for(i=0; i < data.length; i++)
	    data[i] = (int)(Math.random() * 100);
	return data; 
    }

    //create an array of given size and populate it with worst data arrangement 
    static int [] create_worst_data(int size_of_array) {
	int [] data = new int[size_of_array];
	int i; 
	for(i=0; i < data.length; i++)
	    data[i] = data.length - i;
	return data; 
    }

    //create an array of given size and populate it with best data arrangement 
    static int [] create_best_data(int size_of_array) {
	int [] data = new int[size_of_array];
	int i; 
	for(i=0; i < data.length; i++)
	    data[i] = i;
	return data; 
    }

    // function to swap. Would be useful since all need this 
    static void swap(int []d, int i, int j) { 
	int tmp = d[i]; 
	d[i] = d[j]; 
	d[j] = tmp;
    }

    // check if the soring worked on the array 
    static boolean isSorted(int [] data) {
	int i;
	for(i=1; i < data.length; i++)
	    if(data[i] < data[i-1]) break;
	return (i == data.length);
    }

    // If you want just display the array as well :) 
    static void display(int []data) { 
	System.out.println("=======");
	for(int i=0; i < data.length; i++) 
	    System.out.print(data[i] + "  "); 
	System.out.println("\n=======");
    }

    
    /**********************************************************
     *     Implementation of sorting algorithms               *
     *********************************************************/


    // Bubble Sort implementation
    static void bubble_sort(int [] data)  {
	// Implement
        int n=data.length;
        for(int i=0; i < n-1; i++) {
            for(int j=n-1; j >i ; j--) {
                if(data[j]<data[j-1]){
                    swap(data,j,j-1);
                }
            }
        }
    }


    // Selection Sort implementation
    static void selection_sort(int [] data) {
	// Implement
        int n=data.length;
        for(int i=0; i < n-1; i++) {
            int min_index = i;
            for(int j=i+1; j < n; j++) {
                if(data[j]<data[min_index]) {
                    min_index = j;
                }
            }
            swap(data,i,min_index);
        }
    }

    // Insertion Sort implementation
    static void insertion_sort(int [] data) {
	// Implement
        int n=data.length;
        for(int i=1; i < n; i++) {
            int temp = data[i];
            int j = i-1;
            while(j >= 0 && temp < data[j]) {
                data[j+1] = data[j];
                j--;
            }
            data[j+1] = temp;

        }
    }


    /************************************************************************
     *      Main method: tests sorting algorithms for different sizes       *
     ************************************************************************/

    public static void main(String[] args) {

        int[] sizes = {100, 200, 500, 1000};

        for (int size : sizes) {
            System.out.println("\n=== Array Size: " + size + " ===");

            test_algorithm("Bubble Sort", size);
            test_algorithm("Selection Sort", size);
            test_algorithm("Insertion Sort", size);
        }
    }

    //  Measures average runtime for random, best, and worst cases
    static void test_algorithm(String name, int size) {

        int runs = 100; // average over 100 runs

        long total_random = 0;
        long total_best = 0;
        long total_worst = 0;

        for (int i = 0; i < runs; i++) {

            // ---------- RANDOM CASE ----------
            int[] data = create_rand_data(size);
            long startTime = System.nanoTime();
            run_sort(name, data);
            long endTime = System.nanoTime();
            total_random += (endTime - startTime);

            // ---------- BEST CASE ----------
            data = create_best_data(size);
            startTime = System.nanoTime();
            run_sort(name, data);
            endTime = System.nanoTime();
            total_best += (endTime - startTime);

            // ---------- WORST CASE ----------
            data = create_worst_data(size);
            startTime = System.nanoTime();
            run_sort(name, data);
            endTime = System.nanoTime();
            total_worst += (endTime - startTime);
        }

        long avg_random_ns = total_random / runs;
        long avg_best_ns = total_best / runs;
        long avg_worst_ns = total_worst / runs;

        // Convert to milliseconds
        double avg_random_ms = avg_random_ns / 1_000_000.0;
        double avg_best_ms = avg_best_ns / 1_000_000.0;
        double avg_worst_ms = avg_worst_ns / 1_000_000.0;

        System.out.printf(
                "%s:\n  Random = %d ns (%.4f ms)\n  Best   = %d ns (%.4f ms)\n  Worst  = %d ns (%.4f ms)\n",
                name,
                avg_random_ns, avg_random_ms,
                avg_best_ns, avg_best_ms,
                avg_worst_ns, avg_worst_ms
        );
    }

    // Helper method to choose sorting algorithm
    static void run_sort(String name, int[] data) {

        if (name.equals("Bubble Sort")) {
            bubble_sort(data);
        } else if (name.equals("Selection Sort")) {
            selection_sort(data);
        } else if (name.equals("Insertion Sort")) {
            insertion_sort(data);
        }
    }

}