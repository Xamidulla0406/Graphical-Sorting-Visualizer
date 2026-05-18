# Graphical Sorting Visualizer 📊🔢
### Data Structures II — Midterm Exam Project

Welcome to the **Graphical Sorting Visualizer** repository. This interactive, console-based application was developed as a midterm assignment for the **COSC 3100: Data Structures II** curriculum at **Webster University in Tashkent**. 

The project applies robust object-oriented program structuring principles in Java, decoupling user interface modules, array utility mechanics, and core comparison/distribution-based sorting algorithms into isolated packages.

---

## 🎓 Academic Context
* **Institution:** Webster University in Tashkent (WUT)
* **Course:** COSC 3100 - Data Structures II (1T)
* **Author:** Hamidulla Xasanov
* **Assignment:** Midterm Examination Project

---

## 🛠️ Features & System Modules

The application allows users to dynamically initialize arrays (either via automated random generation bounded between 1–100 or through strict manual keyboard inputs) and trace the underlying mutations of sorting passes in real time.

### 1. Supported Sorting Algorithms
* **Selection Sort**: Iteratively scans unsorted partitions to locate minimum target elements, executing structural swaps index-by-index.
* **Merge Sort**: A classic Divide-and-Conquer framework splitting array boundaries recursively before merging sorted subsections.
* **Radix Sort**: A non-comparative distribution algorithm processing integers digit-by-digit through sequential tracking of individual positional places (Ones, Tens, Hundreds).

### 2. Architectural Design & Package Separation
The codebase strictly follows clean programming paradigms, preventing monolithic file growth by segregating modules into specific domain folders:

```text
├── Main.java                      # Main Bootstrap Entry Point
│
├── ui/                            # Terminal Presentation Layers
│   ├── SplashScreenModule.java    # Academic header display panel
│   ├── MainMenuModule.java        # Interactive routing options panel
│   └── InputModule.java           # Scanner capture loops and option switches
│
├── arrayUtils/                    # Data Array Infrastructure
│   ├── GetFillPrintArray.java     # Random generation or manual array ingestion
│   └── PrintArray.java            # Braced format array console logging
│
└── sortingAlgorithms/             # Transactional Logic Execution Layer
    ├── SelectionSort.java         # Comparative minimum tracker loops
    ├── MergeSort.java             # Recursive partitioning and merging hooks
    └── RadixSort.java             # Positional digit counting sort pipeline
