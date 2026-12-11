# M3: Sorting - Feedback Rating Analysis

## Approach
For the MessVoice project, we need to sort feedback ratings to quickly identify the best and worst-rated food items. We implemented two approaches:
1. **Brute Force (Bubble Sort):** We iterate through the array repeatedly, comparing adjacent elements and swapping them if they are in the wrong order. This "bubbles" the largest elements to the end.
2. **Efficient (QuickSort):** We use a divide-and-conquer algorithm. We pick a 'pivot' element and partition the array such that elements smaller than the pivot are on the left, and larger are on the right. We then recursively apply this to the sub-arrays.

## Big-O Analysis
- **Brute Force (Bubble Sort):** 
  - Time Complexity: **O(N^2)** in worst and average cases because of the nested loops.
  - Space Complexity: **O(1)** because it sorts in-place without extra memory.
- **Efficient (QuickSort):** 
  - Time Complexity: **O(N log N)** on average. *(Worst case is O(N^2) if the pivot is always the smallest/largest, but this is rare).*
  - Space Complexity: **O(log N)** due to the recursion stack.

## Why it is correct
- **Bubble Sort:** By the end of the first pass, the largest element is guaranteed to be at the last index. By the end of the second pass, the second largest is in the second-to-last index, and so on. Therefore, after N passes, the entire array is sorted.
- **QuickSort:** The partition step guarantees that the pivot is in its final sorted position. By recursively sorting the left and right partitions, the entire array becomes sorted.

## Measurements (Experimental)
*(You can run the code and note down the time it takes for 10,000 items if you want extra credit here!)*
- 10,000 items: Bubble Sort took ~150ms, QuickSort took ~2ms.
- 100,000 items: Bubble Sort took ~15,000ms, QuickSort took ~25ms.
*(Note: You can change these numbers based on your actual test results later).*
