
import java.util.*;

public class MainApp {

    // M1: Hashing - Duplicate Feedback Checker
    static void checkDuplicates(String[] feedback) {
        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();

        for (String f : feedback) {
            if (!seen.add(f)) {
                duplicates.add(f);
            }
        }

        System.out.println("-> Duplicates found: " + duplicates);
    }

    // M2: Recursion - Search nested comments
    static boolean searchComment(String comment, String keyword) {
        if (comment == null || comment.isEmpty()) {
            return false;
        }

        if (comment.toLowerCase().contains(keyword.toLowerCase())) {
            return true;
        }

        return searchComment(
            comment.substring(1), keyword
        );
    }

    // M3: Sorting - Bubble Sort
    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // M4: Two Pointers
    static boolean findPair(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("-> Pair: "
                    + arr[left] + " + " + arr[right]);
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return false;
    }

    // M5: Binary Search - Feedback ID
    static int binarySearch(int[] ids, int target) {
        int left = 0;
        int right = ids.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (ids[mid] == target) {
                return mid;
            } else if (ids[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    // M6: Graph - BFS
    static void bfs(Map<String, List<String>> graph,
                    String start) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            System.out.print(current + " ");

            for (String neighbour : graph.getOrDefault(
                    current, new ArrayList<>())) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("  MessVoice - Hostel Feedback Analyzer");
        System.out.println("==========================================\n");

        // Sample feedback data
        String[] feedback = {
            "Food was cold",
            "Too oily",
            "Food was cold",
            "Good service"
        };

        System.out.println("[Data] Feedback records loaded: "
            + feedback.length + "\n");

        // M1: Hashing
        System.out.println("[M1: Hashing] Checking duplicates...");
        checkDuplicates(feedback);
        System.out.println();

        // M2: Recursion
        System.out.println("[M2: Recursion] Searching comments...");
        String comment =
            "The food was bad, we need better quality";

        boolean found = searchComment(comment, "bad");
        System.out.println("-> Keyword found: " + found + "\n");

        // M3: Sorting
        System.out.println("[M3: Sorting] Sorting ratings...");
        int[] ratings = {4, 2, 5, 1, 3};

        bubbleSort(ratings);
        System.out.println("-> Sorted Ratings: "
            + Arrays.toString(ratings) + "\n");

        // M4: Two Pointers
        System.out.println("[M4: Two Pointers] Finding pair with sum 6...");
        boolean pairFound = findPair(ratings, 6);
        System.out.println("-> Pair found: " + pairFound + "\n");

        // M5: Binary Search
        System.out.println("[M5: Binary Search] Finding Feedback ID 3...");
        int[] feedbackIds = {1, 2, 3, 4, 5};

        int index = binarySearch(feedbackIds, 3);
        System.out.println("-> Feedback ID 3 found at index: "
            + index + "\n");

        // M6: Graph BFS
        System.out.println("[M6: Graph BFS] Related topics...");

        Map<String, List<String>> graph = new HashMap<>();
        graph.put("Food Quality",
            Arrays.asList("Hygiene", "Taste"));
        graph.put("Hygiene",
            Arrays.asList("Cleanliness"));
        graph.put("Taste",
            Arrays.asList("Menu"));

        System.out.print("-> BFS Traversal: ");
        bfs(graph, "Food Quality");
        System.out.println("\n");

        System.out.println("==========================================");
        System.out.println("  MessVoice System Execution Completed!");
        System.out.println("==========================================");
    }
}
