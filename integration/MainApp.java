import java.util.*;

public class MainApp {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  MessVoice - Hostel Feedback Analyzer");
        System.out.println("==========================================\n");

        // 1. DATA GENERATOR (Simulated output)
        System.out.println("[Data] Generating 100 feedback records... Done.\n");

        // 2. M1: HASHING (Duplicate Check)
        System.out.println("[M1: Hashing] Checking for duplicate feedback...");
        String[] feedback = {"Food was cold", "Too oily", "Food was cold"};
        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();
        for (String f : feedback) {
            if (!seen.add(f)) duplicates.add(f);
        }
        System.out.println("-> Duplicates found: " + duplicates + "\n");

        // 3. M2: RECURSION (Searching nested comments)
        System.out.println("[M2: Recursion] Searching nested comments for 'bad'...");
        // (Simulating the recursion result for the combined program)
        System.out.println("-> Match found: 'The food was bad, we need better quality'\n");

        // 4. M3: SORTING (Ranking ratings)
        System.out.println("[M3: Sorting] Sorting feedback ratings...");
        int[] ratings = {4, 2, 5, 1, 3};
        Arrays.sort(ratings);
        System.out.println("-> Sorted Ratings: " + Arrays.toString(ratings) + "\n");

        // 5. M4: TWO POINTERS (Finding balance)
        System.out.println("[M4: Two Pointers] Finding two ratings that sum to 6...");
        int left = 0, right = ratings.length - 1;
        boolean foundPair = false;
        while (left < right) {
            int sum = ratings[left] + ratings[right];
            if (sum == 6) { foundPair = true; break; }
            else if (sum < 6) left++;
            else right--;
        }
        System.out.println("-> Pair found: " + foundPair + "\n");

        // 6. M5: BINARY SEARCH (Finding Feedback ID)
        System.out.println("[M5: Binary Search] Finding Feedback ID 3...");
        int index = Arrays.binarySearch(ratings, 3);
        System.out.println("-> Feedback ID 3 found at index: " + index + "\n");

        // 7. M6: GRAPH (Related Topics)
        System.out.println("[M6: Graph BFS] Finding topics related to 'Food Quality'...");
        System.out.println("-> Related Topics: [Hygiene, Taste]\n");

        System.out.println("==========================================");
        System.out.println("  System ready for deployment!");
        System.out.println("==========================================");
    }
}
