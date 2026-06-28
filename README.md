# DSA_NOTES
📚 My complete Data Structures &amp; Algorithms learning journey with notes, Java syntax, problem-solving patterns, dry runs, and LeetCode solutions from beginner to advanced.

--------------------------------------------------------------------------------------------------------------------------------------------------------------



# 📚 DSA Notes (Java)

> A complete Data Structures & Algorithms learning repository.

This repository contains all my DSA learning notes from beginner to advanced.

Everything is written in simple language so anyone can understand.

---

# 📌 Goals

✔ Learn DSA from scratch

✔ Master Java DSA

✔ Crack Coding Interviews

✔ Improve Problem Solving

✔ Practice LeetCode

✔ Learn Patterns

✔ Build Strong Logic

---

# Repository Structure

```
DSA-Notes
│
├── 01_Basics
├── 02_Arrays
├── 03_Strings
├── 04_Hashing
├── 05_Recursion
├── 06_Searching
├── 07_Sorting
├── 08_Linked_List
├── 09_Stack
├── 10_Queue
├── 11_Trees
├── 12_BST
├── 13_Heap
├── 14_Graph
├── 15_Backtracking
├── 16_Dynamic_Programming
├── 17_Greedy
├── 18_Bit_Manipulation
├── 19_Tries
├── 20_Advanced
└── LeetCode Solutions
```

---

# 📖 DSA Roadmap

---

# 1. Java Basics

### Topics

- Variables
- Data Types
- Operators
- Loops
- Conditions
- Methods
- Functions
- Arrays
- Strings
- Collections

### Key Points

- Primitive vs Reference
- Memory
- Input Output
- Object Creation
- Static Keyword

### Syntax

```java
int a = 10;

if(a > 5){
    System.out.println(a);
}

for(int i=0;i<5;i++){

}
```

---

# 2. Time Complexity

### Learn

- Big O
- Omega
- Theta

### Complexities

```
O(1)
O(log n)
O(n)
O(n log n)
O(n²)
O(2ⁿ)
O(n!)
```

### Example

```java
for(int i=0;i<n;i++)
```

Time

```
O(n)
```

---

# 3. Arrays

## Topics

- Traversal
- Insertion
- Deletion
- Rotation
- Prefix Sum
- Sliding Window
- Kadane
- Two Pointer
- Merge Arrays
- Frequency Count

### Syntax

```java
int[] arr = {1,2,3};

for(int num : arr){
    System.out.println(num);
}
```

### Important Problems

- Two Sum
- Best Time to Buy Stock
- Product Except Self
- Rotate Array
- Move Zeroes

---

# 4. Strings

Topics

- Reverse
- Palindrome
- Frequency
- Split
- Join
- StringBuilder
- Sliding Window

Syntax

```java
String s = "Hello";

char ch = s.charAt(0);

StringBuilder sb = new StringBuilder();
```

Problems

- Valid Palindrome
- Longest Substring
- Group Anagrams
- Isomorphic Strings

---

# 5. HashMap

Topics

- Frequency Count
- Counting
- Lookup
- Key Value

Syntax

```java
HashMap<Integer,Integer> map = new HashMap<>();

map.put(1,2);

map.get(1);

map.containsKey(1);
```

Problems

- Two Sum
- Top K Frequent
- Majority Element
- Happy Number

---

# 6. HashSet

Topics

- Remove Duplicate
- Lookup
- Unique Elements

Syntax

```java
HashSet<Integer> set = new HashSet<>();

set.add(10);

set.contains(10);
```

---

# 7. Searching

Topics

- Linear Search
- Binary Search
- Lower Bound
- Upper Bound
- Search Insert Position

Syntax

```java
while(low<=high){

}
```

Problems

- Binary Search
- Search Matrix
- Peak Element

---

# 8. Sorting

Topics

- Bubble
- Selection
- Insertion
- Merge
- Quick
- Heap
- Counting
- Radix

Time Complexities

Bubble

```
O(n²)
```

Merge

```
O(n log n)
```

Quick

```
Average O(n log n)
Worst O(n²)
```

---

# 9. Recursion

Topics

- Base Case
- Recursive Case
- Stack Memory

Syntax

```java
void fun(int n){

if(n==0)
return;

fun(n-1);

}
```

Problems

- Factorial
- Fibonacci
- Reverse Array
- Sum

---

# 10. Backtracking

Topics

- Decision Tree
- Undo
- Explore

Problems

- N Queen
- Sudoku
- Permutations
- Combination Sum

---

# 11. Linked List

Topics

- Singly
- Doubly
- Circular

Operations

- Insert
- Delete
- Reverse
- Middle
- Detect Cycle

Problems

- Reverse List
- Merge Lists
- Remove Nth Node

---

# 12. Stack

Topics

- LIFO
- Push
- Pop
- Peek

Syntax

```java
Stack<Integer> st = new Stack<>();

st.push(10);

st.pop();
```

Problems

- Valid Parentheses
- Min Stack
- Daily Temperatures

---

# 13. Queue

Topics

- FIFO
- Deque
- Priority Queue

Syntax

```java
Queue<Integer> q = new LinkedList<>();

q.offer(10);

q.poll();
```

Problems

- Rotten Oranges
- Sliding Window Maximum

---

# 14. Trees

Topics

- DFS
- BFS
- Height
- Diameter
- Traversals

Traversals

- Preorder
- Inorder
- Postorder
- Level Order

Problems

- Maximum Depth
- Same Tree
- Balanced Tree

---

# 15. Binary Search Tree

Topics

- Insert
- Delete
- Search
- Validate BST

Problems

- Lowest Common Ancestor
- Kth Smallest

---

# 16. Heap

Topics

- Max Heap
- Min Heap
- Priority Queue

Syntax

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
```

Problems

- K Largest
- Top K Frequent
- Merge K Lists

---

# 17. Graph

Topics

- BFS
- DFS
- Topological Sort
- Cycle Detection
- Dijkstra
- Bellman Ford
- Floyd Warshall
- MST

Problems

- Number of Islands
- Clone Graph
- Course Schedule

---

# 18. Greedy

Topics

- Local Optimum
- Activity Selection
- Huffman Coding

Problems

- Jump Game
- Gas Station

---

# 19. Dynamic Programming

Topics

- Memoization
- Tabulation
- State
- Transition

Problems

- Fibonacci
- House Robber
- Coin Change
- LIS
- Knapsack

---

# 20. Bit Manipulation

Topics

- AND
- OR
- XOR
- NOT
- Left Shift
- Right Shift

Syntax

```java
int ans = a ^ b;
```

Problems

- Single Number
- Counting Bits

---

# 21. Trie

Topics

- Insert
- Search
- Prefix

Problems

- Word Search
- Implement Trie

---

# 22. Segment Tree

Topics

- Build
- Update
- Query

---

# 23. Fenwick Tree

Topics

- Prefix Sum
- Update
- Query

---

# 24. Union Find

Topics

- Disjoint Set
- Path Compression
- Union by Rank

Problems

- Number of Provinces
- Kruskal

---

# 25. Advanced Algorithms

- KMP
- Rabin Karp
- Z Algorithm
- Manacher
- Tarjan
- Kosaraju
- A*
- Convex Hull

---

# Coding Patterns

- Sliding Window
- Two Pointer
- Fast Slow Pointer
- Prefix Sum
- Monotonic Stack
- Monotonic Queue
- Binary Search on Answer
- BFS
- DFS
- Backtracking
- Divide and Conquer
- Dynamic Programming
- Greedy
- Graph Traversal

---

# Problem Solving Process

1. Understand Problem

2. Dry Run

3. Brute Force

4. Better Approach

5. Optimal Approach

6. Code

7. Dry Run Again

8. Analyze Complexity

---

# Complexity Cheat Sheet

| Operation | Complexity |
|-----------|------------|
| Access Array | O(1) |
| Search Array | O(n) |
| HashMap Search | O(1) |
| Binary Search | O(log n) |
| Heap Insert | O(log n) |
| Queue Push | O(1) |
| Stack Push | O(1) |

---

# Resources

- LeetCode
- GeeksforGeeks
- NeetCode
- HackerRank
- Codeforces
- AtCoder

---

# Progress

- [ ] Java Basics
- [ ] Arrays
- [ ] Strings
- [ ] Hashing
- [ ] Searching
- [ ] Sorting
- [ ] Linked List
- [ ] Stack
- [ ] Queue
- [ ] Trees
- [ ] BST
- [ ] Heap
- [ ] Graph
- [ ] DP
- [ ] Greedy
- [ ] Bit Manipulation
- [ ] Trie
- [ ] Segment Tree
- [ ] Union Find
- [ ] Advanced Algorithms

---

# Author

**Tamilselvan M**

Learning DSA one problem at a time 🚀
