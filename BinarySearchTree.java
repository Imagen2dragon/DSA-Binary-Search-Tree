/**
 * Binary Search Tree (BST) implementation.
 *
 * Supported operations:
 *   - Insertion  : add a new value while maintaining BST property
 *   - Search     : check whether a value exists in the tree
 *   - Traversal  : Inorder, Preorder, Postorder
 *
 * BST Property:
 *   For every node N:
 *     • All values in the LEFT  subtree are LESS    than N
 *     • All values in the RIGHT subtree are GREATER than N
 *
 * Tree built by inserting: 50, 30, 70, 20, 40, 60, 80
 *
 *              50
 *            /    \
 *          30      70
 *         /  \    /  \
 *        20  40  60   80
 */

// ─────────────────────────────────────────────
// BSTNode – a single node in the BST
// ─────────────────────────────────────────────
class BSTNode {
    int     data;
    BSTNode left, right;

    BSTNode(int data) {
        this.data  = data;
        this.left  = null;
        this.right = null;
    }
}

// ─────────────────────────────────────────────
// BST – tree logic (insert, search, traversals)
// ─────────────────────────────────────────────
class BST {

    BSTNode root;

    BST() {
        root = null;
    }

    // ── Insertion ────────────────────────────────────────────────────────────

    /**
     * Public entry point – insert a value into the BST.
     */
    void insert(int data) {
        root = insertRec(root, data);
    }

    /**
     * Recursively find the correct position and insert a new node.
     * Returns the (possibly new) root of the subtree.
     */
    private BSTNode insertRec(BSTNode node, int data) {
        // Base case: empty spot found – place the new node here
        if (node == null) {
            return new BSTNode(data);
        }

        if (data < node.data) {
            node.left  = insertRec(node.left,  data);   // go left
        } else if (data > node.data) {
            node.right = insertRec(node.right, data);   // go right
        }
        // equal values are ignored (no duplicates in this BST)

        return node;
    }

    // ── Search ───────────────────────────────────────────────────────────────

    /**
     * Public entry point – returns true if the value exists in the BST.
     */
    boolean search(int data) {
        return searchRec(root, data);
    }

    /**
     * Recursively search by comparing with each node:
     *   • equal   → found
     *   • smaller → go left
     *   • larger  → go right
     */
    private boolean searchRec(BSTNode node, int data) {
        // Base case: reached a null node → value not found
        if (node == null) return false;

        if (data == node.data) return true;              // found

        return (data < node.data)
                ? searchRec(node.left,  data)            // search left
                : searchRec(node.right, data);           // search right
    }

    // ── Traversals ───────────────────────────────────────────────────────────

    /** Inorder: Left → Root → Right  (produces sorted output for a BST) */
    void inorder(BSTNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    /** Preorder: Root → Left → Right */
    void preorder(BSTNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    /** Postorder: Left → Right → Root */
    void postorder(BSTNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
}

// ─────────────────────────────────────────────
// BinarySearchTree – main entry point
// ─────────────────────────────────────────────
public class BinarySearchTree {

    public static void main(String[] args) {

        BST tree = new BST();

        // ── 1. Insertion ─────────────────────────────────────────────────────
        System.out.println("=== Insertion ===");
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            tree.insert(v);
            System.out.println("Inserted: " + v);
        }

        /*  Resulting tree:
         *
         *              50
         *            /    \
         *          30      70
         *         /  \    /  \
         *        20  40  60   80
         */

        // ── 2. Traversals ────────────────────────────────────────────────────
        System.out.println("\n=== Traversals ===");

        System.out.print("Inorder   (Left -> Root -> Right) : ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Preorder  (Root -> Left -> Right) : ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Postorder (Left -> Right -> Root) : ");
        tree.postorder(tree.root);
        System.out.println();

        // ── 3. Search ────────────────────────────────────────────────────────
        System.out.println("\n=== Search ===");
        int[] searchTargets = {40, 90, 60, 15};
        for (int target : searchTargets) {
            boolean found = tree.search(target);
            System.out.println("Search " + target + " : " + (found ? "Found" : "Not Found"));
        }
    }
}
