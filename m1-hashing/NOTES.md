# M1: Hashing - Duplicate Feedback Checker

## Approach
We use a `HashSet` in Java to track feedback we have already seen. If a new feedback string is already in the set, it is flagged as a duplicate. We also implemented a brute-force nested loop solution to compare performance.

## Big-O
- **Brute Force:** O(n^2) time, O(1) space.
- **Hashing (Efficient):** O(n) time, O(n) space.

## Why it is correct
A `HashSet` only stores unique elements. By checking if an item exists before adding it, we guarantee that we identify all duplicates exactly once.

## Measurements
(Will add timing tests here later)
