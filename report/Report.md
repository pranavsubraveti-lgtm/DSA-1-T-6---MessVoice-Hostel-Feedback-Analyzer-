# DSA-1 Project Report
## MessVoice - Hostel Feedback Analyzer
**Team 6:** Pranav (2620080057), [Teammate 2 Name] (2620080010), Bhanu Singh (2620030707)

---

### 1. Introduction
Hostel messes receive hundreds of pieces of feedback daily, but manually reading through them to find patterns is slow and inefficient. **MessVoice** is a system designed to process this feedback using Data Structures and Algorithms. It helps administrators quickly identify the most common complaints, find the lowest-rated food items, and detect spam/duplicate feedback.

### 2. System Architecture
The project is broken down into individual milestones, each solving a specific problem using a different DSA technique. All algorithms are implemented in Java.

*   **Data Generator (Python):** Generates 100 mock feedback records (IDs, Hostel Blocks, Ratings, Comments) to test our algorithms.
*   **M1: Hashing:** Uses a `HashSet` to detect duplicate feedback strings in **O(N)** time, preventing spam.
*   **M2: Recursion:** Uses Depth-First Search (DFS) to traverse deeply nested comment threads (e.g., replies to replies) to find specific keywords.
*   **M3: Sorting:** Uses QuickSort to rank food items by their ratings, allowing the mess admin to quickly see the worst-rated dishes.
*   **M4: Two Pointers:** Finds pairs of feedback (e.g., balancing a positive and negative review) that sum to a specific target.
*   **M5: Binary Search:** Quickly finds a specific Feedback ID in a sorted database in **O(log N)** time.
*   **M6: Graphs/BFS:** Models related feedback topics as a Graph and uses Breadth-First Search to find all issues related to a specific complaint (e.g., "Food Quality" -> "Hygiene").

### 3. Complexity Analysis
| Milestone | Technique | Brute Force Time | Efficient Time |
| :--- | :--- | :--- | :--- |
| M1 | Hashing | O(N^2) | **O(N)** |
| M2 | Recursion | O(N) | O(N) (Iterative BFS is safer) |
| M3 | Sorting | O(N^2) (Bubble) | **O(N log N)** (QuickSort) |
| M4 | Two Pointers | O(N^2) | **O(N)** |
| M5 | Binary Search | O(N) (Linear) | **O(log N)** |
| M6 | Graph BFS | N/A | **O(V + E)** |

### 4. Conclusion
By integrating these algorithms, MessVoice transforms raw, unstructured student complaints into a structured, queryable format. The system is efficient, scalable, and ready to be integrated into a web or mobile application for hostel administrators.
