# marquee

A collection of Java practice programs covering core data structures, algorithms, recursion, generics, Java Collections Framework usage, and array problem-solving exercises. The repository is structured as an Eclipse Java module project (`marquee`) organized into date-based packages (`june17`–`july24`) and a `capgemin_training` package.

## Tech Stack

- **Language:** Java (Java SE 21, configured with compiler compliance/source/target `21`)
- **Project Setup:** Eclipse Java Project (`marquee/.project`, `marquee/.classpath`) using the Java Module System (`marquee/src/module-info.java`)
- **Dependencies:** Standard Java Development Kit (JDK 21) only (`java.util.*`, `java.lang.*`); no external third-party libraries or build tools

## Project Structure

```text
marquee/
├── .classpath
├── .gitignore
├── .project
├── .settings/
│   ├── org.eclipse.core.resources.prefs
│   └── org.eclipse.jdt.core.prefs
└── src/
    ├── module-info.java
    ├── capgemin_training/
    │   ├── LeftShiftArrayKTimes.java
    │   ├── SecondMax.java
    │   ├── ShiftZerosToLast.java
    │   ├── freq.java
    │   └── leftRotation.java
    ├── june17/
    │   ├── Array.java
    │   ├── DynamicArrays.java
    │   └── LinkedList.java
    ├── june23/
    │   └── CLL.java
    ├── june24/
    │   └── DLL.java
    ├── june25/
    │   ├── CDLL.java
    │   └── Sort.java
    ├── june26/
    │   ├── Recursion.java
    │   ├── StackWithArrays.java
    │   └── StackWithLL.java
    ├── june27/
    │   ├── BinarySearchWithRecursion.java
    │   ├── PalindromeWithRecursion.java
    │   ├── QueueWithArrays.java
    │   ├── QueueWithLL.java
    │   └── ReverseStringWithRecursion.java
    ├── june28/
    │   └── HashTable.java
    ├── june30/
    │   └── generic.java
    ├── july1/
    │   └── generics.java
    ├── july2/
    │   └── HashMapImplementation.java
    ├── july8/
    │   └── Tree.java
    ├── july9/
    │   └── BT.java
    ├── july10/
    │   └── BST.java
    ├── july11/
    │   └── BalancedBST.java
    ├── july14/
    │   └── MinHeap.java
    ├── july15/
    │   ├── GraphUsingAdjacencyList.java
    │   ├── GraphUsingAdjacencyListType2.java
    │   └── GraphUsingAdjacencyMatrix.java
    ├── july18/
    │   └── Arraylist.java
    ├── july21/
    │   └── Queue.java
    ├── july22/
    │   └── VariableArgumentMethod.java
    ├── july23/
    │   ├── HashTable.java
    │   └── treeset.java
    ├── july24/
    │   ├── CharacterFrequency.java
    │   ├── Customer.java
    │   └── CustomerDriver.java
    └── rough/
        └── .gitignore
```

## Programs & Topics Covered

### Arrays & Linked Lists (`june17`, `june23`–`june25`)
- `june17.Array`: Array-backed list supporting `append`, `prepend`, `insert`, `deleteFirst`, `deleteLast`, `deleteIndex`, `getValue`, `sizeIncrease`, and `print`.
- `june17.DynamicArrays`: Resizable array implementation that doubles capacity when full and halves capacity on deletion when `size() <= arr.length / 2`.
- `june17.LinkedList`: Driver for `SinglyLinkedList` supporting prepend, append, indexed insert, deletions, value lookup, and printing.
- `june23.CLL`: Driver for `CircularLinkedList` supporting insertion, deletion, lookup, and traversal.
- `june24.DLL`: Driver for `DoublyLinkedList` supporting forward (`print`) and reverse (`printReverse`) traversal, insertion, and deletion.
- `june25.CDLL`: Driver for `CircularDoublyLinkedList` supporting bidirectional circular operations and forward/reverse printing.

### Sorting & Searching (`june25`, `june27`)
- `june25.Sort`: Implementations of Bubble Sort (`bubble`), Selection Sort (`selection`), and Insertion Sort (`insertion`).
- `june27.BinarySearchWithRecursion`: Interactive CLI program that reads an array, sorts it with `Arrays.sort`, and searches for a target using recursive binary search.

### Stacks & Queues (`june26`–`june27`, `july21`)
- `june26.StackWithArrays`: Resizable array-backed `ArrayStack` with `push`, `pop`, `peek`, and `display`.
- `june26.StackWithLL`: Singly linked list-backed `StackLL`.
- `june27.QueueWithArrays`: Circular resizable array-backed `ArrayQueue` with `enqueue`, `dequeue`, `peek`, and `display`.
- `june27.QueueWithLL`: Linked list-backed `LinkedListQueue`.
- `july21.Queue`: `PriorityQueue` configured with a custom `Comparator<Integer>` (`changeP`) for max-priority ordering.

### Recursion (`june26`–`june27`)
- `june26.Recursion`: Recursive methods for `multiply`, `pow`, `sum`, `evennums`, `oddnums`, and `divisibleBy2and3` from `Scanner` input.
- `june27.PalindromeWithRecursion`: Recursive palindrome check on an input string.
- `june27.ReverseStringWithRecursion`: Recursive string reversal from `Scanner` input.

### Hashing & Maps (`june28`, `july2`, `july23`–`july24`)
- `june28.HashTable`: Generic separate-chaining `HashTable<T>` supporting `insert`, `contains`, `delete`, `display`, `null` keys, and automatic resizing.
- `july2.HashMapImplementation`: Custom generic `HashMap<K, V>` using separate chaining (`Entry<K, V>` and `Node<K, V>`), `put`, `getValue`, `contains`, `display`, and load-factor resizing (`>= 0.75`).
- `july23.HashTable`: Demonstrates `java.util.Hashtable` methods (`put`, `putAll`, `remove`, `replace`, `get`).
- `july24.CharacterFrequency`: Counts character frequencies in an input sentence using `TreeMap<Character, Integer>`.

### Trees, Heaps & Graphs (`july8`–`july11`, `july14`–`july15`)
- `july8.Tree`: Interactive general (n-ary) tree builder and indented level display using `Scanner`.
- `july9.BT`: Interactive binary tree builder with `display`, `preorder`, `postorder`, `inorder`, and `levelorder` traversals.
- `july10.BST`: Binary Search Tree supporting `add`, `contains`, `findMin`, `delete`, `display`, and preorder/inorder/postorder/levelorder traversals.
- `july11.BalancedBST`: Self-balancing BST (AVL tree) tracking node heights with `leftRotate` and `rightRotate`.
- `july14.MinHeap`: Array-based min-heap with bottom-up and top-down heapify (`add`, `peek`, `delete`, `display`).
- `july15.GraphUsingAdjacencyList`: Undirected graph represented with nested `LinkedList<String>` adjacency lists.
- `july15.GraphUsingAdjacencyListType2`: Undirected graph with `Value` nodes, `BFS`, and `DFS`.
- `july15.GraphUsingAdjacencyMatrix`: Undirected graph backed by an `int[][]` adjacency matrix with `add`, `delete`, `getNeighbors`, `BFS`, and `DFS`.

### Generics, Collections & Language Features (`june30`–`july1`, `july18`, `july22`–`july24`)
- `june30.generic`: Demonstrates raw `Object[]` storage (`GO`) vs. a generic class (`GC<T>`).
- `july1.generics`: Simple generic wrapper class `Demo<T>`.
- `july18.Arraylist`: Demonstrates `ArrayList` operations, `Iterator`, `ListIterator`, and heterogeneous elements (`Pen`).
- `july22.VariableArgumentMethod`: Demonstrates Java varargs (`int... vals`) and `var` local variable inference.
- `july23.treeset`: Demonstrates `TreeSet<Integer>` and `reversed()` iteration.
- `july24.Customer` & `july24.CustomerDriver`: Compares lookup timing (`System.nanoTime()`) across `HashMap`, `ArrayList`, and `TreeSet` for `Customer` objects.

### Array Problem-Solving (`capgemin_training`)
- `capgemin_training.LeftShiftArrayKTimes`: Left-rotates an array by `k` positions using array reversal (`rotate` / `reverse`) and includes a `shift` method.
- `capgemin_training.SecondMax`: Finds the second largest element in an input array.
- `capgemin_training.ShiftZerosToLast`: Moves all non-zero elements to the front and zeros to the end of an array.
- `capgemin_training.freq`: Computes element frequencies and prints maximum/minimum frequency counts.
- `capgemin_training.leftRotation`: Demonstrates shifting elements in a sample integer array.

## Running the Programs

Each standalone program defines its own `public static void main` entry point (except `july24.Customer`, which is used by `july24.CustomerDriver`).

### Option 1: Eclipse IDE
1. Ensure **Java SE 21** is installed.
2. In Eclipse, choose **File -> Import -> General -> Existing Projects into Workspace** and select the `marquee/` directory.
3. Open any class containing a `main` method and run it as a **Java Application**.

### Option 2: Command Line (`javac` / `java`)
Compile all sources from the repository root using JDK 21:

```sh
javac -d marquee/bin --module-source-path marquee=marquee/src -m marquee
```

Run any class by specifying its module and fully qualified class name (for example, `july10.BST` or `capgemin_training.SecondMax`):

```sh
java --module-path marquee/bin -m marquee/july10.BST
```
