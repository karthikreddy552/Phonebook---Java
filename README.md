# 📞 PhoneBook Application
### Team 3 – Interfaces + Polymorphism (Strategy Pattern)

**Team Members**
- Gagandeep
- Karthik

---

# 📖 Project Overview

This project is a Java console-based **PhoneBook Application** developed to demonstrate the concepts of:

- Object-Oriented Programming (OOP)
- Inheritance
- Polymorphism
- Interfaces
- Strategy Design Pattern
- Searching Algorithms
- JSON File Handling (Jackson Library)

The application allows users to store different types of contacts and search them using interchangeable search algorithms.

---

# 🎯 Objective

Instead of writing multiple `if-else` conditions to choose a searching algorithm, this application follows the **Strategy Design Pattern**.

The searching algorithm is separated from the PhoneBook class through the `SearchStrategy` interface.

This makes the application:

- Easy to maintain
- Easy to extend
- Follows Open/Closed Principle
- Demonstrates Runtime Polymorphism

---

# 🏗 Class Hierarchy

```
                    Contact
                   /       \
                  /         \
     PersonalContact     BusinessContact
             |
             |
      FamilyContact
```

---

# Search Strategy Hierarchy

```
                SearchStrategy
                      |
      ---------------------------------
      |               |               |
 LinearSearch   BinarySearch   PrefixSearch
```

---

# Contact Types

## Contact (Parent)

Stores common details.

Fields

- Name
- Phone Number

---

## PersonalContact

Extends Contact

Additional Field

- Email

Example

```
Name : Ravi
Number : 91234
Email : ravi@mail.com
```

---

## BusinessContact

Extends Contact

Additional Fields

- Company
- Designation

Example

```
Name : Anita
Number : 98765
Company : Infosys
Designation : Manager
```

---

## FamilyContact

Extends PersonalContact

Additional Field

- Relation

Example

```
Name : Deepa
Number : 99887
Email : deepa@mail.com
Relation : Sister
```

---

# Search Strategies

## 1. Linear Search

Searches contacts by **Name**.

Used because contacts are stored in insertion order (unsorted).

Algorithm

- Start from first contact
- Compare every name
- Stop when found

Time Complexity

```
Best Case     : O(1)

Average Case  : O(n)

Worst Case    : O(n)
```

Space Complexity

```
O(1)
```

---

## 2. Binary Search

Searches contacts by **Phone Number**.

Since Binary Search only works on sorted data, the contacts are sorted by phone number before searching.

Algorithm

- Sort contacts by phone number
- Find middle element
- Compare
- Continue left or right half

Time Complexity

Searching

```
Best Case     : O(1)

Average Case  : O(log n)

Worst Case    : O(log n)
```

Sorting

```
O(n log n)
```

Overall

```
O(n log n)
```

Space Complexity

```
O(n)
```

---

## 3. Prefix Search (Problem 2)

Searches contacts using the first few letters of the name.

Example

Input

```
A
```

Output

```
Anita
Ajay
Anil
```

Time Complexity

```
Best Case     : O(1)

Average Case  : O(n)

Worst Case    : O(n)
```

Space Complexity

```
O(1)
```

---

# Strategy Design Pattern

The PhoneBook never knows which searching algorithm it is using.

It only knows this interface.

```java
SearchStrategy
```

Different search algorithms implement this interface.

```
LinearSearch

BinarySearch

PrefixSearch
```

PhoneBook simply calls

```java
strategy.search(...)
```

At runtime, the correct implementation executes.

This demonstrates

- Runtime Polymorphism
- Loose Coupling
- Open/Closed Principle

---

# Project Structure

```
PhoneBookApplication
│
├── src
│   ├── model
│   │     Contact.java
│   │     PersonalContact.java
│   │     BusinessContact.java
│   │     FamilyContact.java
│   │
│   ├── strategy
│   │     SearchStrategy.java
│   │     LinearSearch.java
│   │     BinarySearch.java
│   │     PrefixSearch.java
│   │
│   ├── service
│   │     PhoneBook.java
│   │     FileOperation.java
│   │
│   ├── main
│   │     Main.java
│   │
│   └── contacts.json
│
├── pom.xml
└── README.md
```

---

# Features

✔ Add Personal Contact

✔ Add Business Contact

✔ Add Family Contact

✔ Search by Name

✔ Search by Number

✔ Search by Prefix

✔ Runtime Strategy Switching

✔ JSON Data Storage

✔ Polymorphism

✔ Inheritance

✔ Interfaces

✔ Strategy Pattern

---

# Sample Menu

```
===== PHONEBOOK MENU =====

1. Add Personal Contact

2. Add Business Contact

3. Add Family Contact

4. Search by Name

5. Search by Number

6. Search by Prefix

7. Display All Contacts

8. Exit
```

---

# Sample Output

## Add Personal Contact

```
Enter Name :
Ravi

Enter Number :
91234

Enter Email :
ravi@mail.com

Personal Contact Added Successfully.
```

---

## Search by Name

```
Enter Name

Ravi

Found

Ravi
91234
ravi@mail.com
```

---

## Search by Number

```
Enter Number

98765

Found

Anita
98765
Infosys
Manager
```

---

## Prefix Search

```
Enter Prefix

A

Matched Contacts

Anita

Ajay

Anil
```

---

# Technologies Used

- Java 17
- Maven
- Jackson Databind
- Object-Oriented Programming
- Strategy Design Pattern
- JSON File Handling

---

# Concepts Demonstrated

- Classes and Objects
- Inheritance
- Multilevel Inheritance
- Interfaces
- Runtime Polymorphism
- Method Overriding
- Strategy Pattern
- JSON Serialization
- JSON Deserialization
- Collections (ArrayList)
- Linear Search
- Binary Search
- Prefix Search
- Sorting
- File Handling

---

# Problem 1

Implemented two searching algorithms using the Strategy Pattern.

- Linear Search
- Binary Search

The PhoneBook uses the selected strategy through the `SearchStrategy` interface without depending on any specific implementation.

---

# Problem 2

Implemented an additional `PrefixSearch` strategy.

The new strategy was integrated by simply creating a new implementation of `SearchStrategy` and assigning it to the `PhoneBook`.

No modifications were required inside the `PhoneBook` class, demonstrating the Open/Closed Principle and the flexibility of the Strategy Design Pattern.

---

# Submission Checklist

- ✅ Contact hierarchy implemented exactly as specified.
- ✅ SearchStrategy interface created.
- ✅ LinearSearch implemented.
- ✅ BinarySearch implemented.
- ✅ PrefixSearch implemented.
- ✅ Runtime polymorphism demonstrated.
- ✅ Strategy Pattern implemented.
- ✅ JSON storage using Jackson.
- ✅ Menu-driven application.
- ✅ Overridden `toString()` methods.
- ✅ Time complexities documented.
- ✅ Clean object-oriented design.

---

# Author

**Karthik**

PhoneBook Application using **Java, Strategy Design Pattern, Interfaces, Polymorphism, Inheritance, and JSON File Handling.**
