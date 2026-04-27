import json
import datetime
import os

try:
    import matplotlib.pyplot as plt
    has_plot = True
except:
    has_plot = False

# global list for expenses
expenses = []

# load data at start
if os.path.exists("data/expenses.json"):
    try:
        f = open("data/expenses.json", "r")
        expenses = json.load(f)
        f.close()
    except:
        pass # if it crashes just ignore

def main():
    print("***********************************")
    print("     Welcome to my Expense Tracker!")
    print("***********************************")
    
    while True:
        print("\nMenu:")
        print("1. Add a new expense")
        print("2. Show my monthly summary")
        print("3. Show insights and pie chart")
        print("4. Quit")
        
        choice = input("Enter your choice: ")
        
        if choice == '1':
            print("\n--- Adding a new expense ---")
            try:
                amt = float(input("Enter amount: "))
                if amt <= 0:
                    print("Amount must be greater than 0")
                    continue
            except ValueError:
                print("That's not a valid number!")
                continue
                
            cat = input("Enter category (like Food, Travel, etc): ")
            if cat == "":
                cat = "Other"
                
            desc = input("Enter description: ")
            
            # get today's date
            today = datetime.datetime.now().strftime("%Y-%m-%d")
            
            new_exp = {
                "date": today,
                "category": cat,
                "amount": amt,
                "description": desc
            }
            
            expenses.append(new_exp)
            
            # save to file right away
            if not os.path.exists("data"):
                os.mkdir("data")
                
            f = open("data/expenses.json", "w")
            json.dump(expenses, f, indent=4)
            f.close()
            
            print("Yay, expense added successfully!")
            
        elif choice == '2':
            print("\n*** My Monthly Summary ***")
            if len(expenses) == 0:
                print("You haven't added any expenses yet.")
            else:
                monthly_totals = {}
                for e in expenses:
                    month = e["date"][0:7] # get year and month
                    if month in monthly_totals:
                        monthly_totals[month] = monthly_totals[month] + e["amount"]
                    else:
                        monthly_totals[month] = e["amount"]
                        
                # print out totals
                for m in monthly_totals:
                    print("Month:", m, "-> Total Spent: $", round(monthly_totals[m], 2))
                    
        elif choice == '3':
            print("\n*** My Insights ***")
            if len(expenses) == 0:
                print("No expenses to show insights for.")
            else:
                cat_totals = {}
                total_all = 0
                
                for e in expenses:
                    c = e["category"]
                    a = e["amount"]
                    if c in cat_totals:
                        cat_totals[c] = cat_totals[c] + a
                    else:
                        cat_totals[c] = a
                    total_all = total_all + a
                    
                # find highest category manually
                highest_cat = ""
                highest_amt = 0
                for c in cat_totals:
                    if cat_totals[c] > highest_amt:
                        highest_amt = cat_totals[c]
                        highest_cat = c
                        
                print("Total Spent Overall: $", round(total_all, 2))
                print("Highest Category: ", highest_cat, "($", round(highest_amt, 2), ")")
                
                print("\nBreakdown by category:")
                for c in cat_totals:
                    pct = (cat_totals[c] / total_all) * 100
                    print("  *", c, ": $", round(cat_totals[c], 2), "(", round(pct, 1), "%)")
                    
                print("\nTip: 💡 You are spending the most on", highest_cat, "maybe cut back there.")
                
                if has_plot == True:
                    print("Making pie chart...")
                    labels = []
                    sizes = []
                    for c in cat_totals:
                        labels.append(c)
                        sizes.append(cat_totals[c])
                        
                    plt.figure(figsize=(8, 6))
                    plt.pie(sizes, labels=labels, autopct='%1.1f%%')
                    plt.title("My Expenses")
                    plt.show()
                else:
                    print("Can't show chart, matplotlib is not installed.")
                    
        elif choice == '4':
            print("Bye!")
            break
            
        else:
            print("Wrong choice, please try again.")

if __name__ == "__main__":
    main()
