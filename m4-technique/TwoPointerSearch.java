import java.util.Arrays;

public class TwoPointerSearch {
    
    // Brute Force: O(N^2) - Checks every possible pair
    public static boolean hasPairBruteForce(int[] ratings, int target) {
        for (int i = 0; i < ratings.length; i++) {
            for (int j = i + 1; j < ratings.length; j++) {
                if (ratings[i] + ratings[j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    // Efficient: Two Pointers O(N) - Requires sorted array
    public static boolean hasPairEfficient(int[] ratings, int target) {
        int left = 0;
        int right = ratings.length - 1;

        while (left < right) {
            int currentSum = ratings[left] + ratings[right];
            
            if (currentSum == target) {
                return true;
            } else if (currentSum < target) {
                left++; // Need a larger sum
            } else {
                right--; // Need a smaller sum
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] ratings = {1, 2, 3, 4, 6, 8};
        int targetSum = 9; // Example: We want to find two ratings that sum to 9 (e.g., 3 and 6)

        System.out.println("Brute Force result: " + hasPairBruteForce(ratings, targetSum));
        System.out.println("Two Pointers (Efficient) result: " + hasPairEfficient(ratings, targetSum));
    }
}
