
import java.util.Arrays;

public class SortingComparison {

    // Bubble Sort
    static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Quick Sort
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int[] original = {64, 25, 12, 22, 11, 90, 45, 33};

        int[] bubbleArray = Arrays.copyOf(original, original.length);
        int[] quickArray = Arrays.copyOf(original, original.length);

        long start = System.nanoTime();
        bubbleSort(bubbleArray);
        long bubbleTime = System.nanoTime() - start;

        start = System.nanoTime();
        quickSort(quickArray, 0, quickArray.length - 1);
        long quickTime = System.nanoTime() - start;

        System.out.println("Original Array: " + Arrays.toString(original));

        System.out.println("\nBubble Sort Result: "
                + Arrays.toString(bubbleArray));

        System.out.println("Bubble Sort Time: "
                + bubbleTime + " ns");

        System.out.println("\nQuick Sort Result: "
                + Arrays.toString(quickArray));

        System.out.println("Quick Sort Time: "
                + quickTime + " ns");
    }
}
