# MessVoice - Hostel Feedback Analyzer
Team 6: Pranav (2620080057, @pranavsubraveti-1gtm), Teammate 2 (2620080010, @username), Teammate 3 (2620030707, @bhanusingh12tha-coder)

## Abstract
MessVoice is an integrated data analysis system designed for hostel students and mess administrators. The primary goal is to replace slow, manual complaint handling with a fast, algorithmic approach. 

The system processes raw student feedback to identify recurring issues with food quality, hygiene, and menu variety. It answers critical questions for the administration, such as: *What are the most common complaints this week? Which food items are rated the lowest?* By using Data Structures and Algorithms (like hashing for duplicate detection, sorting for ranking, and graphs for finding related issues), MessVoice transforms messy text reviews into actionable, data-driven decisions to improve the hostel dining experience.

## How to run
Currently, the core logic for each milestone can be run individually using Java:
1. Navigate to the specific milestone folder (e.g., `m1-hashing`).
2. Compile the Java file: `javac DuplicateChecker.java`
3. Run the file: `java DuplicateChecker`
*(Integration instructions will be added in Week 8).*

## Data
The `data/` folder contains a Python script (`generator.py`) that automatically generates 100 mock feedback records. This is used to test the efficiency of our algorithms. The data includes Feedback IDs, Hostel Blocks, Food Items, Ratings (1-5), and specific Complaints.

## Progress
| Week | Target | Status | Done by |
|------|--------|--------|---------|
| 1 | Data generator | Completed | Pranav |
| 1 | M1 (Hashing) | Completed | Pranav |
| 2 | M2 brute force (Recursion) | Completed | Bhanu |
| 3 | M2 complete (Efficient) | Completed | Bhanu |
| 4 | M3 (Sorting) | Not started | |
| 5 | M4 (Two Pointers) | Not started | |
| 6 | M5 (Binary Search) | Not started | |
| 7 | M6 (Graphs/BFS) | Not started | |
| 8 | Integration, report, demo | Not started | |
