# Lab Task 09 – Creational Design Patterns: Singleton Pattern

## University Information

**University:** University of Engineering and Technology, Abbottabad Campus  
**Department:** Software Engineering  
**Semester:** 5th Semester  
**Subject:** Software Construction  
**Student Name:** Ihsan Ullah  
**Registration Number:** 24ABSWE0026  
**Instructor:** Engr. Rizwan Shah  
**Date:** 24 November 2026  
**Lab:** 09 – Fall 2026

---

## 1. Introduction

This lab focuses on the Singleton Design Pattern, which is a creational design pattern used to ensure that a class has only one instance throughout an application.

In this lab, the Singleton Pattern is implemented in Java through three practical tasks. These tasks demonstrate Lazy Initialization, shared state consistency, race conditions, and thread safety.

## 2. Lab Objectives

- Understand the Singleton Design Pattern.
- Implement a centralized database connection manager.
- Maintain a shared print spooler queue.
- Understand race conditions in a naive Singleton.
- Implement thread safety using `volatile` and Double-Checked Locking.
- Verify Singleton instances using identity hash codes and reference equality.

---

## 3. Project Structure

```text
Lab09
│
├── Source Packages
│   └── com.mycompany.lab09
│       ├── task1
│       │   ├── DatabaseConnectionManager.java
│       │   └── main.java
│       │
│       ├── task2
│       │   ├── PrintSpooler.java
│       │   ├── SoftwareLab1.java
│       │   ├── NetworkingLab2.java
│       │   └── main.java
│       │
│       └── task3
│           ├── AuditLogger.java
│           └── main.java
│
└── README.md
```

---

## 4. Task Descriptions

### Task 1: Centralized Database Connection Manager (Lazy Singleton)

**Description:**

A Singleton class named `DatabaseConnectionManager` is implemented to provide a single shared database connection manager for different university modules.

Three modules are simulated:

- StudentPortal
- FeeBillingService
- AttendanceTracker

**Main Features:**

- Private constructor.
- Static instance variable.
- Lazy initialization using `getInstance()`.
- Constructor counter to track object creation.
- SQL query execution for all three modules.
- Identity hash code and reference equality verification.

**Expected Result:**

All three modules should use the same object, and the constructor should execute only once.

### Task 2: Campus Print Spooler Queue (Shared State Consistency)

**Description:**

A Singleton class named `PrintSpooler` is created to maintain one shared print queue for multiple computer laboratories.

Two client classes are used:

- `SoftwareLab1`
- `NetworkingLab2`

SoftwareLab1 submits two print jobs, while NetworkingLab2 submits one print job.

**Main Features:**

- Singleton PrintSpooler instance.
- Queue implemented using `LinkedList`.
- Add print jobs using `addPrintJob()`.
- Process jobs using `processNextJob()`.
- Check pending jobs using `getPendingJobCount()`.
- Synchronized methods for shared queue operations.
- FIFO (First In, First Out) processing.

**Expected Result:**

Both laboratories should use the same print queue. All three jobs should be processed in FIFO order.

### Task 3: Exposing and Fixing Race Conditions in Naive Singletons

**Description:**

This task demonstrates how multiple threads can create multiple instances of a Singleton when the implementation is not thread-safe.

Five concurrent threads are created to access the `AuditLogger` class.

**Part A: Naive Singleton**

- Uses a static instance variable.
- Does not use synchronization.
- Includes a `Thread.sleep(50)` delay.
- Demonstrates the possibility of multiple object creation.
- Displays identity hash codes of five threads.

**Part B: Fixed Singleton**

The naive implementation is improved using:

- `volatile` keyword.
- `synchronized` block.
- Double-Checked Locking (DCL).
- Two null checks to control object creation.

**Expected Result:**

The naive implementation may create multiple objects, while the fixed implementation ensures that all five threads receive the same Singleton instance.

---

## 5. Technologies Used

- **Programming Language:** Java
- **IDE:** Apache NetBeans
- **Project Type:** Maven Java Application
- **Data Structure:** Queue and LinkedList
- **Concepts:** Singleton Pattern, Lazy Initialization, Synchronization, Multithreading, and Double-Checked Locking.

---

## 6. How to Run the Project

1. Open Apache NetBeans.
2. Open the `Lab09` Maven project.
3. Expand Source Packages.
4. Open the required task package.
5. Right-click its `main.java` file.
6. Select **Run File**.
7. Check the output in the NetBeans Output window.

### Main Classes to Execute

| Task | Package | Main Class |
|---|---|---|
| Task 1 | `com.mycompany.lab09.task1` | `main.java` |
| Task 2 | `com.mycompany.lab09.task2` | `main.java` |
| Task 3 | `com.mycompany.lab09.task3` | `main.java` |

**Note for Task 3:** First execute the naive Singleton implementation and observe its output. Then replace `AuditLogger.java` with the fixed Double-Checked Locking implementation and run the same `main.java` again.

---

## 7. Expected Results

- Task 1 should create only one database connection manager object.
- Task 2 should maintain one shared print queue and process jobs in FIFO order.
- Task 3 should demonstrate the race condition in the naive Singleton.
- The fixed Singleton should provide the same instance to all five threads.

---

## 8. Learning Outcomes

After completing this lab, I learned:

- How the Singleton Design Pattern works.
- How Lazy Initialization creates an object when it is first required.
- How multiple modules can share one object.
- How a shared queue maintains consistent state.
- How race conditions can occur during concurrent access.
- How `volatile` and Double-Checked Locking improve thread safety.

---

## 9. Conclusion

This lab provided practical experience with the Singleton Design Pattern in Java. Three different tasks were implemented to understand centralized resource management, shared state consistency, and thread safety. The naive Singleton demonstrated the possibility of multiple object creation during concurrent access, while the fixed implementation used `volatile` and Double-Checked Locking to maintain a single shared instance.

---

**Student:** Ihsan Ullah  
**Registration No:** 24ABSWE0026  

**End of Lab Task 09 – Fall 2026**
