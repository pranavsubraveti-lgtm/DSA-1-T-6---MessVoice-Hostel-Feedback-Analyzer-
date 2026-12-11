import java.util.*;

public class FeedbackGraph {
    
    public static void main(String[] args) {
        // We use a Map to represent a graph where topics connect to each other
        Map<String, List<String>> graph = new HashMap<>();
        
        // Connecting related feedback topics
        graph.put("Food Quality", Arrays.asList("Hygiene", "Taste"));
        graph.put("Hygiene", Arrays.asList("Food Quality", "Cleanliness"));
        graph.put("Taste", Arrays.asList("Food Quality", "Spices"));
        graph.put("Cleanliness", Arrays.asList("Hygiene"));
        graph.put("Spices", Arrays.asList("Taste"));

        // BFS Traversal to find all related topics starting from "Food Quality"
        System.out.println("--- Finding related feedback topics using BFS ---");
        
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        
        String startTopic = "Food Quality";
        queue.add(startTopic);
        visited.add(startTopic);
        
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("Visited Topic: " + current);
            
            // Check all connected neighbors
            for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }
}
