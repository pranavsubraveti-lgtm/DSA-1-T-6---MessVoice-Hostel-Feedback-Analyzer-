import java.util.Arrays;

public class EfficientSort {

    // Quicksort Algorithm - O(N log N)
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        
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
        int[] ratings = {4, 2, 5, 1, 3, 4, 5};
        System.out.println("Before: " + Arrays.toString(ratings));
        
        quickSort(ratings, 0, ratings.length - 1);
        
        System.out.println("After efficient sort: " + Arrays.toString(ratings));
    }
}
