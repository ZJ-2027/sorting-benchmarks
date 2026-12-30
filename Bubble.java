import java.io.*;
import java.util.*;

public class Bubble {
    public static void main(String[] args) throws IOException {
        String filename = "..\\sortme1000000.txt";
        int maxSize = 1000000;
        int step = 100000;

        // Run with reused array
        System.out.println("Running BubbleSort with reused array:");
        runSortTests(filename, maxSize, step, true);
        
        // Run with reset array
        System.out.println("\nRunning BubbleSort with reset array:");
        runSortTests(filename, maxSize, step, false);
    }

    private static void runSortTests(String filename, int maxSize, int step, boolean reuseArray) throws IOException {
        int[] data = loadData(filename, maxSize);
        for (int size = step; size <= maxSize; size += step) {
            int[] arr = reuseArray ? Arrays.copyOf(data, size) : loadData(filename, size);
            
            long startTime = System.nanoTime();
            int comparisons = 0;
            int swaps = 0;
            int n = arr.length;
            boolean swapped;
            for (int i = 0; i < n - 1; i++) {
                swapped = false;
                for (int j = 0; j < n - i - 1; j++) {
                    comparisons++;
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                        swaps++;
                        swapped = true;
                    }
                }
                if (!swapped) break; // Optimization: Stop if no swaps occurred
            }
            long endTime = System.nanoTime();
            
            System.out.printf("Size: %d, Time: %.3f ms, Comparisons: %d, Swaps: %d\n", size, (endTime - startTime) / 1e6, comparisons, swaps);
        }
    }

    private static int[] loadData(String filename, int size) throws IOException {
        int[] arr = new int[size];
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        int index = 0;
        while ((line = br.readLine()) != null && index < size) {
            arr[index++] = Integer.parseInt(line.trim());
        }
        br.close();
        return arr;
    }
}


