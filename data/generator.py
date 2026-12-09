import csv
import random

# Sample data
food_items = ["Paneer Butter Masala", "Roti", "Dal Fry", "Rice", "Chicken Curry", "Veg Biryani", "Samosa", "Idli"]
complaints = ["Too spicy", "Too oily", "Cold food", "Less quantity", "Hygiene issue", "Tastes great", "Perfect"]
hostels = ["Block A", "Block B", "Block C", "Block D"]

def generate_data(num_records=100):
    with open('mess_feedback.csv', mode='w', newline='') as file:
        writer = csv.writer(file)
        # Write header
        writer.writerow(["Feedback_ID", "Hostel_Block", "Food_Item", "Rating_Out_of_5", "Comment"])
        
        # Write random data
        for i in range(1, num_records + 1):
            writer.writerow([
                i,
                random.choice(hostels),
                random.choice(food_items),
                random.randint(1, 5),
                random.choice(complaints)
            ])
    print(f"Successfully generated {num_records} records in mess_feedback.csv")

if __name__ == "__main__":
    generate_data()
