# Expenso – Smart Expense Tracker

## Overview
Expenso is a console-based application designed to help users manage their financial transactions efficiently. It allows users to store, update, search, and analyze expenses and income while demonstrating key programming concepts such as Object-Oriented Programming (OOP) and data structure performance.

---

## Who Needs This?
Expenso is useful for:
- Students learning programming (OOP & Data Structures)
- Individuals who want a simple way to track expenses
- Anyone interested in understanding how data structures affect performance

---

## Why Do We Need It?
Managing expenses manually or with poorly designed systems can lead to:
- Slow searching when data grows
- Difficulty updating or deleting records
- Poor organization of financial data

Expenso solves this by:
- Structuring data properly using OOP
- Allowing efficient storage and retrieval
- Comparing different data structures (ArrayList vs TreeMap)

---

## How to Use Expenso Properly

### 1. Choose Data Structure
When the program starts, you will be asked to select a storage type:
- 1 → ArrayList (simple, slower search)
- 2 → TreeMap (faster search, sorted data)

Recommendation:
- Use ArrayList for small data
- Use TreeMap for large data

---

### 2. Main Menu Options

After selecting the storage type, you will see a menu:

1. Add Transaction  
2. View All Transactions  
3. Search Transaction  
4. Update Transaction  
5. Delete Transaction  
6. Exit  

---

### 3. Adding a Transaction

When you select Add Transaction, you will be asked for:

- ID → A unique number (you must not repeat it)
- Date → Format depends on your implementation (e.g., YYYY-MM-DD)
- Amount → The value of the transaction
- Category → Example:
  - Food
  - Transport
  - Salary
  - Shopping
- Notes (optional) → Any extra details

Important:
- The ID is very important because it is used to search, update, and delete transactions.

---

### 4. Viewing Transactions

Selecting View All Transactions will display all stored entries.

Tip:
- This helps you confirm your data is saved correctly.

---

### 5. Searching

When selecting Search Transaction:
- Enter the ID

If found:
- The transaction will be displayed

If not:
- The system will show a message (not found)

---

### 6. Updating

To update a transaction:
- Enter the ID
- Modify the fields you want

Make sure the ID exists before updating.

---

### 7. Deleting

To delete:
- Enter the ID

The system will remove that transaction permanently.

---

## Common Mistakes (IMPORTANT)

- Using duplicate IDs 
- Entering wrong date format
- Forgetting the ID when searching
- Not understanding categories (they are just labels, you can choose any)

---

## Key Concept Behind the System

Expenso is not just an app — it demonstrates:

- Encapsulation → Data is protected inside classes  
- Inheritance → Expense and Income extend Transaction  
- Polymorphism → Same operations work on different storage types  
- Data Structures → Performance difference between ArrayList and TreeMap  

---

## Summary

Expenso is a simple but powerful tool that:
- Helps manage financial data
- Demonstrates clean software design
- Shows how performance changes with data structures

It is both a practical application and a learning tool