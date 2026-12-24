// M1: Hashing - Duplicate Feedback Checker (Java)

import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

public class DuplicateChecker {

    // Brute Force: O(n^2)
    public static List<String> bruteForceDuplicates(String[] feedback) {
        List<String> duplicates = new ArrayList<>();
        for (int i = 0; i < feedback.length; i++) {
            for (int j = i + 1; j < feedback.length; j++) {
                if (feedback[i].equals(feedback[j]) && !duplicates.contains(feedback[i])) {
                    duplicates.add(feedback[i]);
                }
            }
        }
        return duplicates;
    }

    // Efficient (Hashing): O(n)
    public static List<String> hashingDuplicates(String[] feedback) {
        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();
        
        for (String text : feedback) {
            if (seen.contains(text)) {
                duplicates.add(text);
            } else {
                seen.add(text);
            }
        }
        return new ArrayList<>(duplicates);
    }

    public static void main(String[] args) {
        String[] feedbackList = {
            "The paneer was too oily today",
            "The rice was cold",
            "The paneer was too oily today", // Duplicate
            "Great food, loved the biryani",
            "The rice was cold"              // Duplicate
        };

        System.out.println("--- Brute Force Approach ---");
        System.out.println(bruteForceDuplicates(feedbackList));

        System.out.println("\n--- Efficient Hashing Approach ---");
        System.out.println(hashingDuplicates(feedbackList));
    }
}
