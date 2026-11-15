# Data Structures in Java

Java code for the undergraduate **Data Structures** course at Giresun University, Department of Computer Engineering. Each `ChapterNN/src` folder holds chapter NN of the course as small, runnable programs. Class, method and variable names are the ones used in the English edition of the course — the textbook, lecture notes and slides — so each program can be read side by side with the book.

Course page, lecture notes, slides, study questions and simulators: <https://sercankulcu.github.io/teaching/data-structures/?lang=en>
Textbook (PDF): <https://sercankulcu.github.io/courses-pdfs/data_structures/Data-Structures.pdf>

The same programs with Turkish identifiers, for the Turkish edition of the course, are in [data-structures-java](https://github.com/sercankulcu/data-structures-java).

## Chapters

| Folder | Chapter | Programs |
|---|---|---|
| `Chapter01` | Introduction | Copying references vs. values (`ReferenceCopying`), generics (`Box`), the `Stack` ADT and `ArrayStack` |
| `Chapter02` | Algorithm Analysis | Complexity examples, linear and binary search, the doubling experiment, prefix averages |
| `Chapter03` | Arrays | Copying and comparing arrays, common array errors, mean/median/mode, Caesar cipher, multidimensional and jagged arrays, linear search, matching elements, insertion and removal, selection/insertion/bubble sort, reversal, transpose, tic-tac-toe |
| `Chapter04` | Recursion | Countdown before and after the call, stack overflow, linear recursion (sum, reversal, slow and fast power), Fibonacci with call counts, memoization and a loop, recursive binary search, Towers of Hanoi, backtracking (subsets, permutations), tail recursion and turning it into a loop, recursion on a linked list |
| `Chapter05` | Linked Lists | Singly, doubly and circular linked lists, a doubly linked list with sentinels, Floyd's cycle detection, a linked structure built from a matrix |
| `Chapter06` | The List ADT and Java Collections | `List` operations, `ArrayList`, `LinkedList`, `Vector`/`Stack`, iterators, removing while iterating, views and unmodifiable lists, `CopyOnWriteArrayList`, a positional list, a list performance benchmark |
| `Chapter07` | Stacks | The `Stack` interface; array, growable-array and linked stacks; string reversal, balanced brackets, next greater element, min-stack, Towers of Hanoi (recursive and with a task stack), stock span, infix → postfix/prefix, postfix evaluation, the call stack of `fact` |
| `Chapter08` | Queues and Deques | Linked queue, circular queue, deque, a queue from two stacks, binary numbers, Josephus, sliding-window maximum, round robin |
| `Chapter09` | Trees | Array representation, recursive and stack-based traversals, level order, expression trees, rebuilding a tree from its traversals, general trees |
| `Chapter10` | Search Trees | Binary search tree, successor/predecessor/range/validation queries, AVL tree, red-black tree, splay tree, a BST of student records |
| `Chapter11` | Priority Queues and Heaps | Unsorted/sorted array and linked-list priority queues, `MaxHeap` (swim, sink, bottom-up construction, key change), heap sort, `PriorityQueue`, k-th largest |
| `Chapter12` | Maps and Hash Tables | Hash functions, separate chaining with resizing, open addressing with deletion markers, linear/quadratic probing and double hashing, `Map` usage and `equals`/`hashCode`, two-sum, hashing student IDs |
| `Chapter13` | Sets and Disjoint Sets | Set operations, a hash set, union/intersection of sorted arrays, bit-vector sets, multiset and multimap, disjoint sets (quick-find, union by size, union by rank with path compression) |
| `Chapter14` | Graphs | Graph representations, BFS and DFS, connected components, bipartite test, topological sort and cycle detection, unweighted shortest paths, Dijkstra, Kruskal, lazy Prim |

## Running the examples

Requires **JDK 17 or later** (some examples use records and `List.of`).

Every file is a standalone program with a `main` method in the default package, and no program waits for keyboard input. To compile and run one chapter:

```bash
cd Chapter07/src
javac -d ../bin *.java
java -cp ../bin BalancedBrackets
```

`Chapter06/src/performance` is in the `performance` package: compile it from `Chapter06/src` with `javac -d ../bin *.java performance/*.java` and run it as `java -cp ../bin performance.ListPerformance`.

Each chapter folder is also an Eclipse project (File → Import → Existing Projects into Workspace).

Every program ends with its expected output in a `/* Expected output: … */` comment. `python ci/run_examples.py` compiles and runs every program and compares the output with that block; the GitHub Actions workflow runs it on every push.
