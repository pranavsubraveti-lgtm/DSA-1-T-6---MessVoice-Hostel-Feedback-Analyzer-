import java.util.Arrays;

public class FeedbackSearch {
    
    // Brute Force: O(N) - Checks every item one by one
    public static int bruteForceSearch(int[] ids, int target) {
        for (int i = 0; i < ids.length; i++) {
            if (ids[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Efficient: Binary Search O(log N) - Requires sorted array
    public static int binarySearch(int[] ids, int target) {
        int left = 0;
        int right = ids.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (ids[mid] == target) {
                return mid; // Found it
            }
            if (ids[mid] < target) {
                left = mid + 1; // Search the right half
            } else {
                right = mid - 1; // Search the left half
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        // Binary search requires the array to be sorted
        int[] feedbackIds = {101, 102, 105, 108, 112, 115, 120};
        int targetId = 112;

        System.out.println("Array of Feedback IDs: " + Arrays.toString(feedbackIds));
        System.out.println("Searching for ID: " + targetId);

        int bruteResult = bruteForceSearch(feedbackIds, targetId);
        int binaryResult = binarySearch(feedbackIds, targetId);

        System.out.println("Brute Force found at index: " + bruteResult);
        System.out.println("Binary Search found at index: " + binaryResult);
    }
}
