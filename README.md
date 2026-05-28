# Task Four – Binary Trees in Java

This task covers two programs: a basic **Binary Tree** with depth-first traversals, and a **Binary Search Tree (BST)** with insertion, search, and traversal operations.

---

## Program 1 – Binary Tree Traversals (`BinaryTree.java`)

### Problem Statement
Create a Binary Tree in Java and perform the following depth-first traversals:
- Inorder Traversal
- Preorder Traversal
- Postorder Traversal

### Tree Structure
```
        1
      /   \
     2     3
    / \   / \
   4   5 6   7
```

### Traversal Types

#### 1. Inorder — Left → Root → Right
Visit the left subtree first, then the root, then the right subtree.  
Commonly used to retrieve BST values in sorted order.

**Output:** `4 2 5 1 6 3 7`

#### 2. Preorder — Root → Left → Right
Visit the root first, then the left subtree, then the right subtree.  
Useful for copying or serializing a tree.

**Output:** `1 2 4 5 3 6 7`

#### 3. Postorder — Left → Right → Root
Visit the left subtree first, then the right subtree, then the root.  
Useful for deleting a tree or evaluating expression trees.

**Output:** `4 5 2 6 7 3 1`

### Classes
| Class | Responsibility |
|---|---|
| `Node` | Stores `data`, `left`, and `right` child references |
| `BinaryTree` | Holds the `root`, traversal methods, and `main` entry point |

### Key Methods
| Method | Description |
|---|---|
| `inorder(Node node)` | Recursively traverses Left → Root → Right |
| `preorder(Node node)` | Recursively traverses Root → Left → Right |
| `postorder(Node node)` | Recursively traverses Left → Right → Root |

All traversals use **recursion**. The base case `if (node == null) return;` stops the recursion at leaf boundaries.

### How to Run
```bash
javac BinaryTree.java
java BinaryTree
```

### Expected Output
```
Binary Tree Traversals
======================
Inorder   (Left -> Root -> Right) : 4 2 5 1 6 3 7
Preorder  (Root -> Left -> Right) : 1 2 4 5 3 6 7
Postorder (Left -> Right -> Root) : 4 5 2 6 7 3 1
```

---

## Program 2 – Binary Search Tree (`BinarySearchTree.java`)

### Problem Statement
Implement a Binary Search Tree (BST) in Java and perform its basic operations:
- Insertion
- Search
- Traversal (Inorder, Preorder, Postorder)

### BST Property
For every node N:
- All values in the **left** subtree are **less than** N
- All values in the **right** subtree are **greater than** N

This property keeps the tree ordered and enables efficient search in **O(log n)** time for balanced trees.

### Tree Structure
Built by inserting: `50, 30, 70, 20, 40, 60, 80`

```
        50
      /    \
    30      70
   /  \    /  \
  20  40  60   80
```

### Operations

#### Insertion
Each new value is compared at every node and placed left (if smaller) or right (if larger) until an empty spot is found. Duplicate values are ignored.

| Inserted | Tree effect |
|---|---|
| 50 | Becomes root |
| 30 | Left of 50 |
| 70 | Right of 50 |
| 20 | Left of 30 |
| 40 | Right of 30 |
| 60 | Left of 70 |
| 80 | Right of 70 |

#### Search
Traverses the tree by comparing the target with each node — go left if smaller, right if larger, until found or a null node is reached.

| Target | Result |
|---|---|
| 40 | Found |
| 90 | Not Found |
| 60 | Found |
| 15 | Not Found |

#### Traversals

| Traversal | Order | Output |
|---|---|---|
| Inorder | Left → Root → Right | `20 30 40 50 60 70 80` (sorted) |
| Preorder | Root → Left → Right | `50 30 20 40 70 60 80` |
| Postorder | Left → Right → Root | `20 40 30 60 80 70 50` |

> Inorder traversal of a BST always produces values in **ascending sorted order**.

### Classes
| Class | Responsibility |
|---|---|
| `BSTNode` | Stores `data`, `left`, and `right` child references |
| `BST` | Holds the `root`, insert, search, and traversal methods |
| `BinarySearchTree` | `main` entry point — builds the tree and runs all operations |

### Key Methods
| Method | Description |
|---|---|
| `insert(int data)` | Public entry point for insertion |
| `insertRec(BSTNode, int)` | Recursively finds the correct position and inserts |
| `search(int data)` | Public entry point for search, returns `true`/`false` |
| `searchRec(BSTNode, int)` | Recursively searches by halving the tree at each step |
| `inorder(BSTNode node)` | Traverses Left → Root → Right |
| `preorder(BSTNode node)` | Traverses Root → Left → Right |
| `postorder(BSTNode node)` | Traverses Left → Right → Root |

### How to Run
```bash
javac BinarySearchTree.java
java BinarySearchTree
```

### Expected Output
```
=== Insertion ===
Inserted: 50
Inserted: 30
Inserted: 70
Inserted: 20
Inserted: 40
Inserted: 60
Inserted: 80

=== Traversals ===
Inorder   (Left -> Root -> Right) : 20 30 40 50 60 70 80
Preorder  (Root -> Left -> Right) : 50 30 20 40 70 60 80
Postorder (Left -> Right -> Root) : 20 40 30 60 80 70 50

=== Search ===
Search 40 : Found
Search 90 : Not Found
Search 60 : Found
Search 15 : Not Found
```

---

## Difference Between Binary Tree and BST

| Feature | Binary Tree | Binary Search Tree |
|---|---|---|
| Structure rule | No ordering rule | Left < Root < Right |
| Search efficiency | O(n) — must check all nodes | O(log n) — halves search space |
| Inorder output | Arbitrary order | Always sorted (ascending) |
| Use case | General hierarchical data | Sorted data, fast lookup |

---

## Files
| File | Description |
|---|---|
| `BinaryTree.java` | Binary Tree with Inorder, Preorder, Postorder traversals |
| `BinarySearchTree.java` | BST with Insertion, Search, and Traversal operations |
| `README.md` | This summary document |
