# CO322 Data Structures & Algorithms 🛠️

![Course](https://img.shields.io/badge/Course-CO322%20Data%20Structures%20%26%20Algorithms-blue)
![Language](https://img.shields.io/badge/Language-Java-red)
![Build](https://img.shields.io/badge/Tools-JDK%20%2F%20VS%20Code-informational)

This folder contains solutions and small demos for multiple CO322 Data Structures & Algorithms lab sessions (mostly Java, with a few Python scripts).

## Contents

- **Lab01/** — Stack ADT + applications
  - `Stack.java` (interface)
  - `ArrayStack.java`, `LinkedStack.java` (implementations)
  - `BalancedParentheses.java`, `HotPotato.java` (applications)
  - `DataStructureTest.java` (runs tests)
- **Lab02/** — Simple sorting algorithms + timing (`Sort.java`)
- **Lab03/** — Binary search after sorting while preserving original indices (`Solution.java`)
- **Lab04/** — Grid/path-style problem solved with DFS (`Solution.java`) + Python scratch files (`python.py`, `python2.py`)
- **Lab05/** — QuickSort implementations
  - `Solution.java` (reads input, sorts)
  - `Solution4.java` (basic benchmarking)
  - `Lab 05/` (alternate solution + test scripts)
- **Lab06/** — AVL Tree implementation + demo (`Main.java`)
- **Lab07/** — Min-Heap implementation + demo (`Solution.java`)
- **Lab08/** — Graph + Dijkstra shortest paths (`Solution.java`)
- **Lab09/** — Graph algorithms
  - Topological Sort: `TopologicalSort.java`, `Task01.py`
  - Transitive Closure: `TransitiveClosure.java`, `Task02.py`

## What I learned

- Implemented core ADTs (Stack) using arrays and linked lists, including edge cases (overflow/underflow).
- Practiced applying stacks to real problems (e.g., balanced parentheses checking).
- Compared basic sorting algorithms (Bubble/Selection/Insertion) and observed how input order affects runtime.
- Used sorting + binary search while keeping track of original indices.
- Worked with grid traversal using DFS and pruning with a distance/visited table.
- Implemented QuickSort (partition + recursion) and explored performance behavior.
- Built and tested tree/heap structures (AVL rotations, Min-Heap operations).
- Implemented graph algorithms (Dijkstra shortest paths, topological sorting, transitive closure).

## How to run

### Java
Prerequisite: a JDK installed so `javac` and `java` are available.

From this folder (PowerShell):

```powershell
cd .\Lab01
javac *.java
java DataStructureTest
```

Other labs follow the same pattern:

```powershell
cd ..\Lab02
javac Sort.java
java Sort

cd ..\Lab06
javac Main.java
java Main
```

Labs that have `Solution.java` can generally be run as:

```powershell
javac Solution.java
java Solution
```

If a program expects standard input, you can pipe input in PowerShell:

```powershell
Get-Content .\input.txt | java Solution
```

### Python
Prerequisite: Python 3 installed.

```powershell
cd .\Lab09
python .\Task01.py
python .\Task02.py
```

(If `python` is not on PATH on your system, use the Python launcher: `py -3 .\Task01.py`.)
