# M5: Binary Search

## Approach
We need to find a specific Feedback ID in our system.
1. **Brute Force (Linear Search):** We loop through the array one by one from the beginning until we find the target ID.
2. **Efficient (Binary Search):** Since the IDs are sorted, we repeatedly divide the search interval in half. We check the middle element. If it's the target, we return it. If the target is larger, we search the right half; if smaller, the left half.

## Big-O Analysis
- **Brute Force (Linear Search):** 
  - Time Complexity: **O(N)** because in the worst case, we check every element.
  - Space Complexity: **O(1)**.
- **Efficient (Binary Search):** 
  - Time Complexity: **O(log N)** because the search space is halved each time.
  - Space Complexity: **O(1)** because we use an iterative approach.

## Why it is correct
Binary search works because the array is sorted. By comparing the target to the middle element, we can definitively eliminate half of the remaining elements from the search, guaranteeing that if the target exists, we will find it in at most O(log N) steps.
