// M2: Recursion - Brute Force & Efficient Approach (Java)

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RecursiveSearch {

    static class FeedbackNode {
        String comment;
        List<FeedbackNode> replies;

        FeedbackNode(String comment) {
            this.comment = comment;
            this.replies = new ArrayList<>();
        }
    }

    // 1. Brute Force Recursive Approach O(N)
    public static List<String> findKeywordBruteForce(FeedbackNode node, String keyword) {
        List<String> matches = new ArrayList<>();

        if (node.comment.toLowerCase().contains(keyword.toLowerCase())) {
            matches.add(node.comment);
        }

        for (FeedbackNode reply : node.replies) {
            matches.addAll(findKeywordBruteForce(reply, keyword));
        }
        return matches;
    }

    // 2. Efficient Iterative Approach using Queue (Breadth-First Search) O(N)
    // Prevents StackOverflowError on deeply nested comments
    public static List<String> findKeywordEfficient(FeedbackNode root, String keyword) {
        List<String> matches = new ArrayList<>();
        Queue<FeedbackNode> queue = new LinkedList<>();
        
        queue.add(root);

        while (!queue.isEmpty()) {
            FeedbackNode current = queue.poll();

            if (current.comment.toLowerCase().contains(keyword.toLowerCase())) {
                matches.add(current.comment);
            }

            // Add all replies to the queue to check next
            queue.addAll(current.replies);
        }
        return matches;
    }

    public static void main(String[] args) {
        FeedbackNode root = new FeedbackNode("The food was bad");
        
        FeedbackNode reply1 = new FeedbackNode("Yes, too oily");
        FeedbackNode reply2 = new FeedbackNode("I disagree");
        FeedbackNode reply2_1 = new FeedbackNode("The food was bad, we need better quality");

        reply2.replies.add(reply2_1);
        root.replies.add(reply1);
        root.replies.add(reply2);

        System.out.println("--- Brute Force (Recursive) ---");
        System.out.println(findKeywordBruteForce(root, "bad"));

        System.out.println("\n--- Efficient (Iterative Queue) ---");
        System.out.println(findKeywordEfficient(root, "bad"));
    }
}
