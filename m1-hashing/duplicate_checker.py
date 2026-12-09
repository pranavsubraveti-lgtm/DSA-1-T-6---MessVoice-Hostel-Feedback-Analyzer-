# M1: Hashing - Duplicate Feedback Checker

feedback_list = [
    "The paneer was too oily today",
    "The rice was cold",
    "The paneer was too oily today", # Duplicate
    "Great food, loved the biryani",
    "The rice was cold"              # Duplicate
]

# Brute Force: O(n^2)
def check_duplicates_brute_force(feedback):
    duplicates = []
    for i in range(len(feedback)):
        for j in range(i + 1, len(feedback)):
            if feedback[i] == feedback[j]:
                duplicates.append(feedback[i])
    return list(set(duplicates))

# Efficient (Hashing): O(n)
def check_duplicates_hashing(feedback):
    seen = set()
    duplicates = set()
    for text in feedback:
        if text in seen:
            duplicates.add(text)
        else:
            seen.add(text)
    return list(duplicates)

print("--- Brute Force Approach ---")
print(check_duplicates_brute_force(feedback_list))

print("\n--- Efficient Hashing Approach ---")
print(check_duplicates_hashing(feedback_list))
