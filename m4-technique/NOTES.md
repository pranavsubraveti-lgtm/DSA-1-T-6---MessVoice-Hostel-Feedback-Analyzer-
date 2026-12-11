# M4: Two Pointers Technique

## Approach
For this milestone, we used the Two Pointers technique to find if there are two feedback ratings in our system that add up to a specific target score (e.g., finding a balance of positive and negative feedback). 
1. **Brute Force:** We use two nested loops to check every possible pair of ratings. 
2. **Efficient (Two Pointers):** We assume the array is sorted. We place one pointer at the start (left) and one at the end (right). If the sum of the two numbers is too small, we move the left pointer right. If it's too large, we move the right pointer left. 

## Big-O Analysis
- **Brute Force:** 
  - Time Complexity: **O(N^2)** because of the nested loops checking all pairs.
  - Space Complexity: **O(1)**.
- **Efficient (Two Pointers):** 
  - Time Complexity: **O(N)** because we only traverse the array once with the two pointers.
  - Space Complexity: **O(1)**.

## Why it is correct
The Two Pointers approach is correct because the array is sorted. If the current sum is less than the target, we know that no number to the left of `left` could possibly form the target with `right` (since they are even smaller). Therefore, moving `left` forward is safe. Similarly, if the sum is too large, moving `right` backward is safe. This narrows down the search space without missing any pairs.
