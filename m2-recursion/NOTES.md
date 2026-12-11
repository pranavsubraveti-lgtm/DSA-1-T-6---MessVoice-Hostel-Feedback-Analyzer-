# M2: Recursion (Complete)

## Approach
We implemented two ways to traverse a nested tree of feedback comments:
1. **Brute Force:** A recursive Depth-First Search (DFS).
2. **Efficient:** An iterative Breadth-First Search (BFS) using a Queue. This is more efficient for very deep trees because it prevents `StackOverflowError`.

## Big-O
- **Brute Force (DFS):** O(N) time, O(D) space (where D is depth).
- **Efficient (BFS):** O(N) time, O(W) space (where W is max width of the tree).

## Why it is correct
Both methods visit every single node (comment) in the tree exactly once, ensuring no feedback is missed. The efficient method just changes *how* it keeps track of the next nodes to visit.
