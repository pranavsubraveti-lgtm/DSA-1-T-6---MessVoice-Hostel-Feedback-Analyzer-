// M2: Recursion - Brute Force Approach (Java)

import java.util.ArrayList;
import java.util.List;

public class RecursiveSearch {

    // Simple class to represent a comment and its replies
    static class FeedbackNode {
        String comment;
        List<FeedbackNode> replies;

        FeedbackNode(String comment) {
            this.comment = comment;
            this.replies = new ArrayList<>();
        }
    }

    // Recursive Brute Force Search
    public static List<String> findKeywordBruteForce(FeedbackNode node, String keyword) {
        List<String> matches = new ArrayList<>();

        // Check current node
        if (node.comment.toLowerCase().contains(keyword.toLowerCase())) {
            matches.add(node.comment);
        }

        // Recursively check all replies
        for (FeedbackNode reply : node.replies) {
            matches.addAll(findKeywordBruteForce(reply, keyword));
        }

        return matches;
    }

    public static void main(String[] args) {
        // Building the nested feedback tree
        FeedbackNode root = new FeedbackNode("The food was bad");
        
        FeedbackNode reply1 = new FeedbackNode("Yes, too oily");
        FeedbackNode reply2 = new FeedbackNode("I disagree");
        FeedbackNode reply2_1 = new FeedbackNode("The food was bad, we need better quality");

        reply2.replies.add(reply2_1);
        root.replies.add(reply1);
        root.replies.add(reply2);

        System.out.println("Searching for 'bad'...");
        List<String> results = findKeywordBruteForce(root, "bad");
        
        for (String r : results) {
            System.out.println("- " + r);
        }
    }
}
