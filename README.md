# 🗳️ Online Voting System — Data Structures & Algorithms (DSA) Final Project

A Java-based **Online Voting System** with a Graphical User Interface (GUI) designed to simulate a secure and efficient digital election process. This project demonstrates the practical implementation of core **Data Structures and Algorithms** concepts in a real-world application.

---

## ✨ Features

- 🔐 **User & Admin Authentication:** Secure login for voters and election administrators.
- 👥 **Voter Registration:** Add and manage eligible voters.
- 🗳️ **Cast Vote (GUI):** Interactive Swing-based graphical interface to cast votes easily.
- 🚫 **Duplicate Vote Prevention:** Ensures each registered voter can vote only once.
- 📊 **Live Results & Winner Declaration:** Instantly tallies votes and displays the leading candidate.
- ⚡ **Efficient Data Handling:** Uses optimized data structures for fast lookup, insertion, and vote counting.

---

## 🧠 Data Structures & Algorithms Used

*(Note: Apne code ke hisaab se exact DSA names confirm/update kar lein)*
- **HashMap / HashSet:** For storing voters, candidates, and ensuring unique vote validation in \(O(1)\) average time.
- **ArrayList / LinkedList:** Dynamic storage for candidate lists and vote records.
- **Sorting / Searching:** To sort candidates by vote count and declare results.
- **Object-Oriented Programming (OOP):** Encapsulation of voter, candidate, and election logic.

---

## 📂 Project Files

| File | Description |
| :--- | :--- |
| `VotingSystem.java` | Complete Java source code including GUI components and DSA logic. |
| `VotingSystem.jar` *(or `Final Project DSA.jar`)* | Pre-built Executable JAR file for direct GUI launch. |
| `OnlineVotingSystem_Report.pdf` | Detailed project report with architecture, complexity analysis, and documentation. |

---

## 🚀 How to Run

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher installed on your system.
- **IntelliJ IDEA** (optional, for viewing/editing source code).

### Option 1: Run the Executable JAR (Easiest)
Double-click the executable JAR file (`VotingSystem.jar` / `Final Project DSA.jar`), **OR** run the following command in terminal:

```bash
java -jar VotingSystem.jar
