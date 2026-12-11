# M2: Recursion

## Approach
We use a recursive Depth-First Search (DFS) to traverse a nested tree of feedback comments and replies. The brute-force approach checks every node one by one.

## Big-O
- **Time Complexity:** O(N) where N is the total number of comments in the nested tree.
- **Space Complexity:** O(D) where D is the maximum depth of the recursion tree (due to the call stack).

## Why it is correct
The function checks the current comment for the keyword, then recursively calls itself on every reply. This guarantees every single comment in the tree is checked exactly once.
