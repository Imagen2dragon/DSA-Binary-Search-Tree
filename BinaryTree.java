/**
 * Binary Tree implementation with Inorder, Preorder, and Postorder traversals.
 *
 * Tree structure used in this example:
 *
 *            1
 *          /   \
 *         2     3
 *        / \   / \
 *       4   5 6   7
 *
 * Expected output:
 *   Inorder   (Left -> Root -> Right) : 4 2 5 1 6 3 7
 *   Preorder  (Root -> Left -> Right) : 1 2 4 5 3 6 7
 *   Postorder (Left -> Right -> Root) : 4 5 2 6 7 3 1
 */

// ─────────────────────────────────────────────
// Node class – represents a single tree node
// ─────────────────────────────────────────────
class Node {
    int  data;
    Node left, right;

    Node(int data) {
        this.data  = data;
        this.left  = null;
        this.right = null;
    }
}

// ─────────────────────────────────────────────
// BinaryTree – root, traversal methods, and main
// ─────────────────────────────────────────────
public class BinaryTree {

    Node root;

    // Constructor – empty tree
    BinaryTree() {
        root = null;
    }

    // ── 1. Inorder: Left → Root → Right ─────────────────────────────────────
    void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);                      // visit left subtree
        System.out.print(node.data + " ");       // visit root
        inorder(node.right);                     // visit right subtree
    }

    // ── 2. Preorder: Root → Left → Right ────────────────────────────────────
    void preorder(Node node) {
        if (node == null) return;

        System.out.print(node.data + " ");       // visit root
        preorder(node.left);                     // visit left subtree
        preorder(node.right);                    // visit right subtree
    }

    // ── 3. Postorder: Left → Right → Root ───────────────────────────────────
    void postorder(Node node) {
        if (node == null) return;

        postorder(node.left);                    // visit left subtree
        postorder(node.right);                   // visit right subtree
        System.out.print(node.data + " ");       // visit root
    }

    // ── Main: build the tree and run all three traversals ───────────────────
    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        /*  Manually build the tree:
         *
         *            1
         *          /   \
         *         2     3
         *        / \   / \
         *       4   5 6   7
         */
        tree.root                    = new Node(1);
        tree.root.left               = new Node(2);
        tree.root.right              = new Node(3);
        tree.root.left.left          = new Node(4);
        tree.root.left.right         = new Node(5);
        tree.root.right.left         = new Node(6);
        tree.root.right.right        = new Node(7);

        System.out.println("Binary Tree Traversals");
        System.out.println("======================");

        System.out.print("Inorder   (Left -> Root -> Right) : ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Preorder  (Root -> Left -> Right) : ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Postorder (Left -> Right -> Root) : ");
        tree.postorder(tree.root);
        System.out.println();
    }
}
