# M2: Recursion

## Approach
We implemented two ways to traverse a nested tree:
1. **Brute Force:** A recursive Depth-First Search (DFS).
2. **Efficient:** An iterative Breadth-First Search (BFS) using a Queue.

## Big-O
- **Brute Force (DFS):** O(N) time, O(D) space.
- **Efficient (BFS):** O(N) time, O(W) space.

## Why it is correct
Both methods visit every node exactly once. The efficient method uses a queue to prevent StackOverflow errors on deep trees.

