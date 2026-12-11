# M6: Graph Traversal (Breadth-First Search)

## Approach
In the MessVoice system, feedback topics are often related (e.g., "Food Quality" is connected to "Hygiene" and "Taste"). We model this as a Graph, where topics are nodes and connections are edges.
To find all topics related to a specific complaint, we use **Breadth-First Search (BFS)**:
1. We start at the target topic and put it in a Queue.
2. We mark it as visited.
3. We pop items from the queue, look at their neighbors, and if a neighbor hasn't been visited, we add it to the queue and mark it as visited.

## Big-O Analysis
- **Time Complexity:** **O(V + E)** where V is the number of topics (vertices) and E is the number of connections (edges). We visit every node and edge exactly once.
- **Space Complexity:** **O(V)** because we need to store the Queue and the Visited Set, which in the worst case will hold all vertices.

## Why it is correct
BFS is guaranteed to find the shortest path (or minimum number of connections) between the starting topic and any other related topic. By using a `visited` set, we prevent infinite loops in case the graph has cycles (e.g., Topic A connects to Topic B, and Topic B connects back to Topic A).
