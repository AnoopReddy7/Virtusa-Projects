# Smart Expense Tracker

A Python command-line application to track, categorize, and analyze your daily expenses.

## Features
- **Log Expenses**: Add daily expenses with date, category, amount, and description.
- **Monthly Summary**: View a breakdown of your spending month-over-month.
- **Insights & Visualizations**: See a pie chart of your expenses by category, and get suggestions on where to reduce spending based on your highest category.

## Prerequisites
- Python 3.6+
- [matplotlib](https://matplotlib.org/) (for pie charts)

## Setup

1. Install dependencies:
   ```bash
   pip install -r requirements.txt
   ```

2. Run the application:
   ```bash
   python main.py
   ```

## Structure
- `data/` - Stores your `expenses.json` file.
- `expense_tracker/` - Core logic including storage, analytics, visualizations, and CLI.
- `main.py` - Application entry point.
