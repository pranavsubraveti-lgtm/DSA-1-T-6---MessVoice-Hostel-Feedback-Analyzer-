# Final Integration

## Approach
This folder contains the final combined program (`MainApp.java`). It ties together all the DSA techniques developed in the previous milestones into one single console application. 
The program simulates the lifecycle of the MessVoice system:
1. **Data Generation:** Simulates loading feedback data.
2. **M1 (Hashing):** Detects duplicate spam feedback.
3. **M2 (Recursion):** Searches nested comment threads for keywords.
4. **M3 (Sorting):** Sorts ratings to easily find the worst/best items.
5. **M4 (Two Pointers):** Finds balancing pairs in the feedback.
6. **M5 (Binary Search):** Quickly looks up a specific feedback ID.
7. **M6 (Graphs/BFS):** Maps out related complaint topics for administrators.

## How to run
1. Open a terminal.
2. Compile the file: `javac MainApp.java`
3. Run the file: `java MainApp`

## Why it is correct
Each module is implemented and tested independently in its own folder. The integration file simply calls the core logic of each module in sequence to demonstrate a complete, end-to-end pipeline for the project.
