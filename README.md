# 🗳️ Online Voting System — Data Structures & Algorithms Final Project

**Institute of Business Management (IoBM)**  
College of Computer Science & Information Systems  
**Course:** Data Structures and Algorithms (CSP-221) — Fall 2026 (3rd Semester)  
**Instructor:** Shayan Faiz  

A Java Swing desktop application that demonstrates the practical implementation of core **Data Structures and Algorithms** to manage voter registration, queue-based voting, candidate management, activity logging, and ranked election results.

---

## 👥 Project Team

| Name | Student ID |
| :--- | :--- |
| **Haseeb Ahmed** | 20251-39916 |
| **Laiba Malik** | 20251-38973 |
| **Ahmed Abdullah** | 20251-39117 |

---

## 🛠️ Tools & Technologies

- **Language:** Java 25
- **GUI Toolkit:** Java Swing (`JFrame`, `JTabbedPane`, `JPanel`, `JComboBox`, `JTextArea`)
- **IDE / Tools:** IntelliJ IDEA / Visual Studio Code
- **Exception Handling:** Custom `InvalidInputException` with `Check` validation utilities

---

## 📌 Project Overview

Voting requires records to be stored, ordered, and counted accurately. The **Online Voting System** is an in-memory Java desktop application divided into three functional tabs:

1. **Voters** (`VoterPanel`, `VoterData`)
2. **Voting Booth** (`BoothPanel`, `VoterQueue`)
3. **Admin & Results** (`AdminPanel`, `CandidateList`, `ActivityStack`)

Three default candidates (**1. Ali, 2. Sara, 3. Ahmed**) are loaded automatically when the application starts. The system allows up to **50 registered voters**, automatically assigns unique IDs starting from **1001**, and enforces strict voting rules.

---

## ✨ System Modules & Features

| Module | Main Classes | Description |
| :--- | :--- | :--- |
| **Voters** | `VoterPanel`, `VoterData` | Registers a voter with validated name (2–30 letters, no digits) and age (18–120). Automatically assigns unique ID from `1001`. Displays registered voters in ascending ID order. |
| **Voting Booth** | `BoothPanel`, `VoterQueue` | Registered voters join a FIFO queue. Only the voter at the **front** of the queue can cast a secret vote by entering a candidate number. Prevents duplicate voting. |
| **Admin & Results** | `AdminPanel`, `CandidateList`, `ActivityStack` | Password-protected admin area (`admin123`). Allows adding/removing candidates before voting begins (ballot locks once first vote is cast), displays results sorted by votes, detects ties, and shows recent activity (newest first). |

---

## 🧠 Data Structures & Algorithms Implemented

1. **Hash Table with Quadratic Probing (`VoterData`)**
   - Table size: `101`, Max voters: `50`.
   - Stores and searches voter records using `(id % SIZE + i * i) % SIZE` probing.

2. **Binary Search Tree (`VoterData`)**
   - Maintains voter records ordered by voter ID.
   - In-order traversal (`collectInOrder`) lists all registered voters in ascending ID order.

3. **Queue — FIFO (`VoterQueue`)**
   - Implemented using a singly linked list (`front`, `rear`, `enqueue`, `dequeue`, `peek`).
   - Ensures only the voter at the front can cast a vote.

4. **Singly Linked List (`CandidateList`)**
   - Dynamic candidate storage with insertion (`add`), linear search (`search`), and deletion (`remove`).
   - Ballot lock check via `votingStarted()`.

5. **Selection Sort (`CandidateList.results()`)**
   - Ranks candidates in descending order of vote count.
   - Declares the leading candidate or reports a tie at the top.

6. **Stack — LIFO (`ActivityStack`)**
   - Implemented using a singly linked list.
   - Records recent actions and displays them newest-first.

7. **Custom Input Validation (`InvalidInputException`, `Check`)**
   - Validates numeric ranges and name patterns using regex `\p{L}[\p{L} .'-]{1,29}`.

---

## 🔄 Application Workflow

1. **Voter Registration:** Enter name and age → validated → stored in hash table and BST with auto-assigned ID.
2. **Queue Entry:** Eligible registered voter joins the FIFO voting queue.
3. **Voting:** Front voter enters candidate number → vote counted → voter removed from queue.
4. **Administration:** Enter admin password (`admin123`) → add/remove candidates before first vote; ballot locks after voting starts.
5. **Results & Activity:** Candidates ranked via Selection Sort; recent actions displayed newest-first via Stack.

---

## 📂 Project Files

| File | Description |
| :--- | :--- |
| `VotingSystem.java` | Complete Java Swing source code containing all classes and DSA implementations. |
| `Final Project DSA.jar` | Pre-built executable JAR file for direct GUI launch. |
| `OnlineVotingSystem_Report.pdf` | Detailed final project report including architecture, source code, and analysis. |

---

## 🚀 How to Run

### Prerequisites
- **Java (JDK 8 or higher, tested on Java 25)** installed.

### Option 1: Double-Click / Executable JAR (GUI)
Double-click `Final Project DSA.jar` **OR** run in terminal:

```bash
java -jar "Final Project DSA.jar"

```
